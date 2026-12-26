<#
.SYNOPSIS
Creates the Math Hyperdrive signing identity in the vault. Owner-run.
.DESCRIPTION
Dry run by default (-DryRun also accepted); -Live performs the vault writes. Logs to .tmp and ends OK or FAILED.
#>
[CmdletBinding()]
param([switch]$Live, [switch]$DryRun)
Set-StrictMode -Version Latest
$ErrorActionPreference = 'Stop'
. "$PSScriptRoot/owner-run.ps1"
Initialize-OwnerRun 'provision-signing'
$record = Join-Path $RepoRoot 'src/android/releases/signing-certificate.json'
$lineage = Join-Path $RepoRoot 'src/android/releases/signing.lineage'
$key = Join-Path $RepoRoot ".tmp/signing-$([guid]::NewGuid()).p12"
$previous = $env:ASTRO_MATH_SIGN_PASSWORD
$failure = $null

function New-VaultPassword {
    $bytes = New-Object byte[] 32
    $rng = [Security.Cryptography.RandomNumberGenerator]::Create()
    try { $rng.GetBytes($bytes) } finally { $rng.Dispose() }
    return [Convert]::ToBase64String($bytes)
}
# Windows PowerShell 5.1 turns redirected native stderr into a terminating error under 'Stop'.
function Invoke-ProvisionCommand([string]$Failure, [scriptblock]$Command, [switch]$ReportStdout) {
    $ErrorActionPreference = 'Continue'
    $global:LASTEXITCODE = 1
    $output = @(& $Command 2>&1)
    if ($LASTEXITCODE -ne 0) {
        $detail = @($output | Where-Object { $ReportStdout -or $_ -is [Management.Automation.ErrorRecord] }) -join ' '
        throw "$Failure (exit $LASTEXITCODE): $detail"
    }
    $output | Where-Object { $_ -isnot [Management.Automation.ErrorRecord] }
}
function Save-VaultPassword([string]$Title, [string]$Value) {
    $item = @{ title = $Title; category = 'PASSWORD'; fields = @(
        @{ id = 'password'; type = 'CONCEALED'; purpose = 'PASSWORD'; value = $Value }
    ) } | ConvertTo-Json -Depth 5
    $null = Invoke-ProvisionCommand 'Vault write failed' { $item | & op item create --vault Agents --format json - }
}

try {
    if ($DryRun -or !$Live) {
        Write-Log 'Dry run. Would create signing password and PKCS12 document in Agents, then record the public certificate.'
        Write-Log 'Dry run: nothing was written to the vault. Pass -Live to provision.'
    } else {
        Write-Log 'Checking local pin and Agents inventory'
        if ((Get-Content -LiteralPath $record -Raw | ConvertFrom-Json).certificateSha256) { throw 'Already pinned' }
        if (Test-Path -LiteralPath $lineage) { throw 'Existing signing lineage' }
        Get-Command op, keytool -CommandType Application -ErrorAction Stop | Out-Null
        $names = @('Math Hyperdrive signing password', 'Math Hyperdrive signing key')
        $inventory = Invoke-ProvisionCommand 'Vault unavailable' { & op item list --vault Agents --format json }
        if (!$inventory) { throw 'Vault unavailable: empty inventory' }
        foreach ($item in ($inventory | ConvertFrom-Json)) {
            if ($names -contains $item.title) { throw 'Existing vault item' }
        }

        Write-Log 'Generating permanent signing identity'
        $env:ASTRO_MATH_SIGN_PASSWORD = New-VaultPassword
        Add-LogSecret $env:ASTRO_MATH_SIGN_PASSWORD
        $null = Invoke-ProvisionCommand 'Key generation failed' -ReportStdout {
            & keytool -genkeypair -keystore $key -storetype PKCS12 -alias astro-math -keyalg RSA -keysize 4096 -validity 10000 -dname 'CN=Math Hyperdrive' -storepass:env ASTRO_MATH_SIGN_PASSWORD -keypass:env ASTRO_MATH_SIGN_PASSWORD
        }
        $cert = [Security.Cryptography.X509Certificates.X509Certificate2]::new(
            $key, $env:ASTRO_MATH_SIGN_PASSWORD, [Security.Cryptography.X509Certificates.X509KeyStorageFlags]::EphemeralKeySet)
        $sha = [Security.Cryptography.SHA256]::Create()
        try {
            $pin = [BitConverter]::ToString($sha.ComputeHash($cert.RawData)).Replace('-', '').ToLowerInvariant()
        } finally { $sha.Dispose(); $cert.Dispose() }

        Write-Log 'Storing signing password'
        Save-VaultPassword $names[0] $env:ASTRO_MATH_SIGN_PASSWORD
        Write-Log 'Storing keystore document'
        $null = Invoke-ProvisionCommand 'Document storage failed' { & op document create $key --title $names[1] --vault Agents --format json }
        Write-Log 'Recording public certificate'
        $json = '{ "certificateSha256": "' + $pin + '" }'
        [IO.File]::WriteAllText($record, $json + [char]10, [Text.UTF8Encoding]::new($false))
        Write-Log $pin
    }
} catch {
    $failure = $_.Exception.Message
} finally {
    $env:ASTRO_MATH_SIGN_PASSWORD = $previous
    try {
        if (Test-Path -LiteralPath $key) { Remove-Item -LiteralPath $key -Force }
    } catch { $failure = "$failure Cleanup failed for $key" }
}
if ($failure) { Complete-OwnerRun 1 $failure }
Complete-OwnerRun 0

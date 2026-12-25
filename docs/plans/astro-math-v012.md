# v0.1.2: updates that install, an icon, and playtest fixes

Mode: prototype. Ticket dk-18199fe3 / dk-9425576c. Written for sign-off from the briefs the work was built from.

## Owner asks (verbatim)

| # | Owner's words | Acceptance before release | Post-apply (pending: owner's phone) |
|---|---|---|---|
| 1 | "Having trouble updating. And no icon" | APK signer equals the committed keystore, versionCode above 0.1.1, launcher icon declared | Installs after one uninstall, later builds update in place; icon shows |
| 2 | "All right I don't like the music so let's remove the music for right now come up with something better later" | No music player code or Music switch; "better music" filed | No music heard |
| 3 | "when I get a wrong answer the thing the square thing comes and flies at the ship but it's not an asteroid they're not shaped like asteroids" | The incoming object is drawn as an irregular cratered rock | Looks like an asteroid |
| 4 | "the shield goes down to zero and then regenerates it doesn't take a tick off right just like it should be three lives three Shield icons every hit I lose a shield item and then when I lose my shield just came over right back over at the beginning of the beginning of the level" | Three icons; one lost per hit; no refill; third loss restarts the level | Same on device |

## Validation

- Metric: (a) APK signer certificate, versionCode and launcher icon; (b) shield behaviour in the engine; (c) presence of music code and the Music switch.
- Method: (a) compare the published v0.1.1-s1 APK with the built 0.1.2 APK using apksigner and aapt; (b) and (c) compare the source and JVM tests at both SHAs, and read the ANU fastCheck JUnit reports for the built revision.
- Target: (a) signer 8fa7ea2a..., code 3, icon present; (b) one shield per hit, no time-based recharge, restart at zero shields; (c) absent.
- Baseline: main at 04603ca (before the change). Built revision: 692571b (its code equals the release head; later commits are docs only).
- Post-apply exception: behaviour on the owner's phone is pending until their playtest; no agent can install on it.

# Orchard JAR inventory

- Bytes: 5668864
- SHA-256: 0f787ee8ddf6552b5d663e8b1de321184b003dc660d0ede11e942acf74a91c88
- Class entries: 624
- dev/hawk22e/core/client entries: 63
- Name matches: 0
- Class constant-pool string hits: 22

## Exact Aimbot class-family check
- The uploaded JAR does not contain  or any matching nested classes.
- The uploaded JAR has 22 obfuscated classes with Aimbot/aim-related constant-pool strings; their decompilations and strings are collected separately.
- Candidate source files copied: 29

## Aim module leads
-  references AimMode, HitboxMode, TargetMode, AimPriority, VarianceState, TargetCandidate, AimCandidate, RotationProfile, AssistTuning, TargetParameters, SmoothedAim and SmoothAxisResult.
-  contains AimCandidate fields including target position, entity ID, score, distance, angular distance and health.
-  contains VarianceState, StableAimPointCache, TargetCandidate, AssistTuning, SmoothedAim, AimBias, SmoothAxisResult and RotationProfile.
-  is referenced by the player's look bridge mixin as the Aim Assist owner; the decoded module label still needs confirmation.
- Decompiled focused sources are under ; the raw CFR output remains under .

## Decompiler matches
- CFR Java files: 0
- Vineflower Java files: 0

## Decoded Aim Assist module metadata

The two-layer string decoder recovered the module label and settings from `dev/virel/obf/i1l`:

- **Module:** Aim Assist
- **Description:** “Smoothly pulls your crosshair towards an opponent.”
- This is distinct from `AimOptimizerMouseMixin`. The uploaded JAR does not contain the previously suspected `dev/hawk22e/core/client/aaaaaac.class` path; the actual Aim Assist module in this binary is `dev/virel/obf/i1l`.

Decoded enum values:

- **AimMode:** `NORMAL` (Balanced), `LEGIT` (Gentle), `LINEAR` (Linear), `EASE_OUT` (Ease Out), `SMOOTH` (Smooth).
- **HitboxMode:** `CENTER`, `BODY_PART`, `EDGE`.
- **TargetMode:** `FOV`, `CLOSEST`, `HEALTH`, `LAST_HIT`.
- **Preferred Part / AimPriority:** `HEAD`, `CHEST`, `LEGS`.

Decoded defaults and controls from the module constructor:

- AimMode NORMAL; HitboxMode CENTER; TargetMode FOV; Preferred Part HEAD.
- Aim Part multi-select defaults to head.
- Range 3.65 blocks; FOV 180 degrees; Strength 45; Smoothness 72; Reaction Time 90 ms.
- Aim Deadzone 0.35; Aim Drift 8; Hand Tremor 6; Pitch Ratio 75.
- Horizontal Speed range 55–75; Vertical Speed range 45–68.
- Edge Offset 0.12 blocks (used only for EDGE mode).
- Players Only and Weapon Only enabled by default.
- Aim While Clicking disabled; Allow Override enabled; Holding Bind Only disabled; Free Camera disabled.
- A separate Hold Bind key setting exists in addition to the module enable toggle.

The full aiming method bodies are still under investigation. CFR/Vineflower source and bytecode inventories are retained above; the next pass adds the Minecraft intermediary classpath so CFR can resolve the mod's Minecraft types instead of dropping method bodies.

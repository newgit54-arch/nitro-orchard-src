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

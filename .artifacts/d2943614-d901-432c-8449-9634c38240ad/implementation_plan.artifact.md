# Implementation Plan - Fix AAR Metadata Errors

The project is failing to build because `androidx.lifecycle:lifecycle-runtime-compose:2.11.0` requires `compileSdk 37` and `Android Gradle Plugin 9.1.0`, which are not currently met by the project configuration. Additionally, SDK 37 is not installed on the system.

## Proposed Changes

### Build Configuration

#### [MODIFY] [libs.versions.toml](file:///C:/All App/SubscriptionShield/gradle/libs.versions.toml)
- Downgrade `lifecycleRuntimeCompose` version from `2.11.0` to `2.8.7` to match `lifecycleRuntimeKtx` and maintain compatibility with AGP 8.7.3 and API 35.

#### [MODIFY] [build.gradle.kts](file:///C:/All App/SubscriptionShield/app/build.gradle.kts)
- Ensure `compileSdk` is set to `35` (it was previously attempted at `37` which failed due to missing SDK).
- Update `targetSdk` to `35` to stay reasonably up to date while avoiding the requirements of the newer preview SDKs.

## Verification Plan

### Automated Tests
- Run `./gradlew :app:assembleDebug` to verify the build completes successfully.
- Run a project sync to ensure no other dependency conflicts arise.

### Manual Verification
- None required beyond successful build.

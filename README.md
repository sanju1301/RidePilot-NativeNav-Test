# RidePilot Native Navigation Test

Standalone **native Android Java** test, not the full RidePilot app. Its only purpose is to distinguish a Flutter plugin terms issue from a native Google Navigation SDK issue. The screen shows a status line, Retry button and native NavigationFragment.

- Package: `com.ridepilot.navtest` (separate from RidePilot; does not replace it)
- SDK: Google Navigation SDK 8.1.0
- Android minimum: API 26 (Realme 5 Android 10 is eligible)
- No Flutter, Places SDK or Bluetooth dependencies.

## Build
1. Create a separate **private** GitHub repository `RidePilot-NativeNav-Test`, upload this folder's contents.
2. Add repository secret `GOOGLE_MAPS_API_KEY` containing your Navigation SDK-enabled API key. Or use a separate test key restricted to Navigation SDK.
3. In Actions, run `Build Native Navigation Test APK`.
4. Download `RidePilot-NativeNav-Test-APK` artifact and install on Realme 5.
5. Grant Location. Acknowledge Google terms if shown. Report exact status: SUCCESS, TERMS_NOT_ACCEPTED, NOT_AUTHORIZED or NETWORK_ERROR.

**Key restrictions:** This APK has a different package name and GitHub debug signing certificate. If the key is restricted to the original `com.ridepilot.ridepilot`, this test may return NOT_AUTHORIZED. Prefer a dedicated, quota-limited test key and register the test package and signing SHA-1; don't publish unrestricted keys.

This source has not been compiled locally because Android SDK and Gradle are unavailable in the execution environment. Build success and SDK behavior must be validated by GitHub Actions and on-device testing. Do not ride while testing.

# My Expense Tracker for Android

Android Studio project containing the offline Expense Tracker WebView app.

## Build a signed APK
1. Open the `ExpenseTracker` folder in Android Studio (JDK 17, Android SDK 35).
2. Let Gradle sync. If Android Studio asks to install SDK 35, allow it.
3. Choose **Build > Generate Signed Bundle / APK > APK**.
4. Select **Create new** keystore and save the keystore/password securely. Choose **release**, then **Create**.
5. Install the generated `app-release.apk` on your Android phone.

## Important
- This package contains source code, **not a prebuilt or signed APK**. The build environment used to prepare it has no Android SDK or Gradle installed.
- The Android WebView stores records locally. Uninstalling or clearing app data deletes them. Use Export TXT regularly.
- Export writes a timestamped TXT file into Android Downloads on Android 10+; import opens the Android document picker.
- On Android 9 and earlier, native export to Downloads requires additional compatibility handling. Android 10+ is recommended.
- App storage is separate from your browser's storage: import your previous TXT backup to migrate existing records.
- Imports use the original matching logic (reason + amount); same description and amount on distinct dates may be treated as duplicates. Review this before using import for repeated purchases.

## No Android Studio: build on GitHub Actions
1. Create a **new** GitHub repository (recommended: `my-expense-tracker-android`).
2. Extract this ZIP, then upload the **contents** of the `ExpenseTracker` folder to the repository root, including `.github/workflows/build-apk.yml`.
3. Open the repository's **Actions** tab, select **Build Expense Tracker APK**, then **Run workflow**.
4. When the workflow succeeds, open the run and download the **MyExpenseTracker-APK** artifact ZIP.
5. Extract `app-debug.apk` and install it on your Android phone. This is a debug-signed APK for personal use, not a Play Store release.

Note: GitHub's browser uploader may hide dot-folders; verify `.github/workflows/build-apk.yml` exists in the repository. If it does not, create it via GitHub's **Add file > Create new file** option with that path and paste its contents.

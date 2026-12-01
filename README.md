# Bike Checklist Android
Prototype WebView using the original Google Form. No automatic Submit.

Build: create a GitHub repository, upload all project files including .github, open Actions > Build Android APK > Run workflow. Download BikeChecklist-APK artifact, unzip and install app-debug.apk. Alternatively use Android Studio with SDK 35 and Gradle 8.9.

First use: fill a real inspected passing bicycle, record the template on each page before manually moving forward. Review every answer before submitting. Add only bicycles whose actual results match the template. Individual faulty bicycles are filled manually (code is prefilled if recognized). Confirmation detection and page selectors are unverified against the live form. If uncertain, stop and check the original form; do not resend until the previous submission is confirmed. Local storage is not a verified server receipt. The app restricts navigation to the original form, so login-required forms may not work. Debug APK is for testing only. No live submissions were made.

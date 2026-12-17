# SRX CYBER WARFARE LAB

A mobile-first Android training companion for authorised, isolated cybersecurity learning.

## Teams
- **Red Team:** offensive-security concepts and exercises limited to the authorised lab.
- **Blue Team:** monitoring, detection, triage and response.
- **Purple Team:** collaborative validation and improvement.

## Android APK
Every push to `main`, and every manual workflow dispatch, runs the Android build in GitHub Actions. Open the repository's **Actions** tab, select **Build SRX Android APK**, open a successful run, and download the artifact named **SRX-Cyber-Warfare-Lab-debug-apk**. Extract the ZIP to find `app-debug.apk`.

This is a debug APK for testing, not a signed Play Store release.

## Current scope
The first Android preview includes the team selector, overview, starter mission briefs and profile placeholder. It does not yet provision virtual machines, execute scans, provide cloud accounts, sync progress, or connect to SRX CYBER INTELLIGENCE. Those capabilities require a separately deployed and secured backend and isolated lab infrastructure.

## Safety
All exercises must run only against intentionally vulnerable lab targets, local simulations, or systems for which the learner has explicit authorisation. Never expose vulnerable lab services directly to the public internet.

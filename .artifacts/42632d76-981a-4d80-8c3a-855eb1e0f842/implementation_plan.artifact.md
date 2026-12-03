# Implementation Plan - Improve Error Logging and Robustness for Data Loading

## Problem Statement
The user reports that data is still not showing up in the app, resulting in the "Gagal Loading" (Retry) screen. When network calls fail or JSON parsing fails, the error is caught silently in `HomeViewModel`, making it hard to diagnose the exact cause in Logcat. Furthermore, Retrofit's converter factory might reject responses if the PHP backend returns non-JSON content types (like `text/html` or `text/plain`).

## Proposed Changes

### Repository & Network Layer (`ContainerApp.kt`)
- Make Retrofit's converter factory more resilient by handling potential content-type variations or ensuring logging clearly captures response bodies.

### ViewModel Layer (`HomeViewModel.kt`)
- Print the exact stack trace and exception message (`e.printStackTrace()`, `Log.e(...)`) inside the `catch` block of `loadSiswa()` so any network exception, HTTP error, or JSON serialization/parsing error is clearly printed to Logcat with tag `HomeViewModel`.

## Verification Plan

### Automated Tests
- Run existing unit tests (`app:testDebugUnitTest`).

### Manual Verification
- Re-run the app, check Logcat for detailed error logs if loading fails.

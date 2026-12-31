# Microsoft sign-in setup for Echo

Echo uses Firebase Authentication for its existing Google sign-in and for Microsoft sign-in. The Android app starts Microsoft's hosted sign-in page through Firebase; Firebase completes the OAuth exchange. The app does not collect or store Microsoft passwords or the Microsoft client secret.

## Supported accounts

Configure the Microsoft app registration for **Accounts in any organizational directory and personal Microsoft accounts**. This allows:
- Personal Microsoft accounts (Outlook.com, Hotmail, Live)
- Work accounts in Microsoft Entra ID
- School accounts in Microsoft Entra ID

The Firebase Microsoft provider uses the tenant-independent `common` authority by default. Do not replace it with `organizations` or `consumers` if all three account categories are required.

## One-time provider configuration

These steps require access to the Echo Firebase project and a Microsoft Entra app registration:

1. In Microsoft Entra admin center, create an app registration for Echo.
2. Set **Supported account types** to **Accounts in any organizational directory and personal Microsoft accounts**.
3. Add the Firebase OAuth callback URL as a Web redirect URI. In Firebase Console, open **Authentication → Sign-in method → Microsoft** and copy the callback URL shown there. It normally has this form:
   `https://<your-firebase-project-id>.firebaseapp.com/__/auth/handler`
4. Create a client secret in the Microsoft app registration.
5. In Firebase Console, open **Authentication → Sign-in method → Microsoft**, enable the provider, and enter the Microsoft Application (client) ID and client secret. Save the provider.
6. In Firebase Console → Project settings → Your apps → Echo Android app, add the SHA-1 fingerprint(s) for the signing certificates used by the app (debug and release as applicable).
7. Confirm the Microsoft provider is enabled and test personal, work, and school accounts.

**Secret handling:** enter the client secret only in Firebase Console. Never commit it to GitHub, `google-services.json`, Gradle files, or Android source code.

## App behavior

- The sign-in screen shows **Continue with Microsoft** beside the existing Google option.
- Tapping it opens Microsoft's hosted account-selection/sign-in experience.
- Firebase automatically creates the Echo Firebase user record on a user's first successful Microsoft sign-in.
- Subsequent sign-ins use the same Firebase identity.
- The app checks Firebase's pending OAuth result after Activity recreation so the user is not unnecessarily asked to restart the sign-in flow.

## Important account-linking note

If the same person first signs in with Google and later uses Microsoft, Firebase may treat those as separate provider identities unless account linking is deliberately implemented. Do not automatically merge accounts based only on matching email addresses. Add an explicit, authenticated account-linking flow if Echo later needs one.

## References

- [Firebase: Authenticate Using Microsoft on Android](https://firebase.google.com/docs/auth/android/microsoft-oauth)
- [Microsoft: Supported account types](https://learn.microsoft.com/en-us/entra/identity-platform/supported-account-types)
- [Microsoft: MSAL Android overview](https://learn.microsoft.com/en-us/entra/msal/android)

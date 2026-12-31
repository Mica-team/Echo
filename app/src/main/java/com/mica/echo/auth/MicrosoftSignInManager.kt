package com.mica.echo.auth

import android.app.Activity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.OAuthProvider

/**
 * Microsoft sign-in through Firebase Authentication.
 *
 * Firebase owns the OAuth authorization-code exchange and token validation.
 * The Microsoft client secret must stay in Firebase Console, never in this app.
 */
class MicrosoftSignInManager {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    fun signIn(
        activity: Activity,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        val provider = OAuthProvider.newBuilder("microsoft.com").apply {
            // Show the Microsoft account picker, as users may have several accounts.
            addCustomParameter("prompt", "select_account")
        }

        auth.startActivityForSignInWithProvider(activity, provider.build())
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener { error ->
                onError(error.localizedMessage ?: "Microsoft sign-in failed.")
            }
    }

    /**
     * Firebase's OAuth UI can cause Android to recreate the Activity.
     * Check for an in-flight result when the sign-in screen is composed again.
     */
    fun resumePendingSignIn(
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        val pendingResult = auth.pendingAuthResult ?: return

        pendingResult
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener { error ->
                onError(error.localizedMessage ?: "Microsoft sign-in failed.")
            }
    }
}

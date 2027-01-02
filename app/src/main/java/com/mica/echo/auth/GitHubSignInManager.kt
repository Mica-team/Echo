package com.mica.echo.auth

import android.app.Activity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.OAuthProvider

/**
 * GitHub sign-in through Firebase Authentication.
 *
 * Configure the GitHub provider in Firebase Console. Keep the GitHub OAuth
 * client secret in Firebase Console; never put it in the Android app.
 */
class GitHubSignInManager {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    fun signIn(
        activity: Activity,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        val provider = OAuthProvider.newBuilder("github.com").apply {
            addScopes(listOf("read:user", "user:email"))
        }

        auth.startActivityForSignInWithProvider(activity, provider.build())
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener { error ->
                onError(error.localizedMessage ?: "GitHub sign-in failed.")
            }
    }

    /**
     * Firebase's OAuth UI can recreate the Activity. Resume its pending result
     * when the authentication screen is composed again.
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
                onError(error.localizedMessage ?: "GitHub sign-in failed.")
            }
    }
}

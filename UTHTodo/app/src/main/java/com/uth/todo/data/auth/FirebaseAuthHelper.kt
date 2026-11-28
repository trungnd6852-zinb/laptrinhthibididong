package com.uth.todo.data.auth

import android.content.Context
import android.content.Intent
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.tasks.await

data class AuthUser(
    val name: String,
    val email: String
)

object FirebaseAuthHelper {

    fun isFirebaseConfigured(context: Context): Boolean {
        val webClientIdRes = context.resources.getIdentifier(
            "default_web_client_id",
            "string",
            context.packageName
        )
        return webClientIdRes != 0 && FirebaseApp.getApps(context).isNotEmpty()
    }

    fun getGoogleSignInClient(context: Context): GoogleSignInClient? {
        val webClientIdRes = context.resources.getIdentifier(
            "default_web_client_id",
            "string",
            context.packageName
        )
        if (webClientIdRes == 0) return null

        val webClientId = context.getString(webClientIdRes)
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(webClientId)
            .requestEmail()
            .build()
        return GoogleSignIn.getClient(context, gso)
    }

    suspend fun handleGoogleSignInResult(data: Intent?): Result<AuthUser> {
        return try {
            val task = GoogleSignIn.getSignedInAccountFromIntent(data)
            val account = task.getResult(ApiException::class.java)
            val idToken = account.idToken
                ?: return Result.failure(IllegalStateException("Không lấy được Google ID Token."))

            val credential = GoogleAuthProvider.getCredential(idToken, null)
            val authResult = FirebaseAuth.getInstance().signInWithCredential(credential).await()
            val firebaseUser = authResult.user
                ?: return Result.failure(IllegalStateException("Đăng nhập Firebase thất bại."))

            Result.success(
                AuthUser(
                    name = firebaseUser.displayName?.takeIf { it.isNotBlank() } ?: "Sinh viên UTH",
                    email = firebaseUser.email ?: account.email ?: ""
                )
            )
        } catch (e: ApiException) {
            Result.failure(IllegalStateException("Google Sign-In lỗi (mã ${e.statusCode}): ${e.localizedMessage}"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun signOut(context: Context) {
        if (FirebaseApp.getApps(context).isNotEmpty()) {
            FirebaseAuth.getInstance().signOut()
        }
        getGoogleSignInClient(context)?.signOut()
    }
}

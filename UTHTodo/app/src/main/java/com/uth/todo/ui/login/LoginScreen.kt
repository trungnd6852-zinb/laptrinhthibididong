package com.uth.todo.ui.login

import android.app.Activity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.outlined.Circle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.uth.todo.data.auth.FirebaseAuthHelper
import com.uth.todo.ui.theme.*
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(
    onBack: (() -> Unit)? = null,
    onGoogleLoginSuccess: (name: String, email: String) -> Unit,
    onGuestContinue: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val googleSignInLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            scope.launch {
                isLoading = true
                errorMessage = null
                val authResult = FirebaseAuthHelper.handleGoogleSignInResult(result.data)
                isLoading = false
                authResult.onSuccess { user ->
                    onGoogleLoginSuccess(user.name, user.email)
                }.onFailure { err ->
                    errorMessage = err.message ?: "Đăng nhập Google thất bại."
                }
            }
        } else {
            isLoading = false
            errorMessage = "Đã hủy đăng nhập Google."
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(UTHWhite)
            .padding(horizontal = 24.dp, vertical = 16.dp)
    ) {
        if (onBack != null) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.size(36.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.ArrowBackIosNew,
                    contentDescription = "Quay lại",
                    tint = UTHBlack,
                    modifier = Modifier.size(18.dp)
                )
            }
        } else {
            Spacer(modifier = Modifier.height(36.dp))
        }

        Spacer(modifier = Modifier.height(24.dp))

        // App Logo Box
        Box(
            modifier = Modifier
                .size(72.dp)
                .background(UTHBlue, RoundedCornerShape(18.dp)),
            contentAlignment = Alignment.Center
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(6.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = null,
                        tint = UTHWhite,
                        modifier = Modifier.size(16.dp)
                    )
                    Box(
                        modifier = Modifier
                            .width(24.dp)
                            .height(6.dp)
                            .background(UTHWhite, RoundedCornerShape(3.dp))
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Circle,
                        contentDescription = null,
                        tint = UTHWhite.copy(alpha = 0.7f),
                        modifier = Modifier.size(16.dp)
                    )
                    Box(
                        modifier = Modifier
                            .width(18.dp)
                            .height(6.dp)
                            .background(UTHWhite.copy(alpha = 0.5f), RoundedCornerShape(3.dp))
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Chào mừng đến với\nUTH Todo",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = UTHBlack,
            lineHeight = 34.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Đăng nhập để lưu công việc và đồng bộ\ntrên mọi thiết bị của bạn.",
            fontSize = 15.sp,
            color = UTHGray,
            lineHeight = 22.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.Sync,
                contentDescription = null,
                tint = UTHBlue,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = "Tự động sao lưu, không lo mất dữ liệu",
                fontSize = 14.sp,
                color = UTHBlack
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.Devices,
                contentDescription = null,
                tint = UTHBlue,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = "Dùng trên điện thoại, máy tính bảng",
                fontSize = 14.sp,
                color = UTHBlack
            )
        }

        if (errorMessage != null) {
            Spacer(modifier = Modifier.height(16.dp))
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = UTHRed.copy(alpha = 0.1f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = errorMessage!!,
                    color = UTHRed,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // Continue with Google (Firebase Auth)
        OutlinedButton(
            onClick = {
                errorMessage = null
                if (!FirebaseAuthHelper.isFirebaseConfigured(context)) {
                    errorMessage = "Chưa có file app/google-services.json từ Firebase Console. Hãy thêm file cấu hình Firebase hoặc chọn Dùng thử."
                    return@OutlinedButton
                }
                val client = FirebaseAuthHelper.getGoogleSignInClient(context)
                if (client == null) {
                    errorMessage = "Thiếu default_web_client_id. Hãy bật Google Sign-In trong Firebase Console và tải lại google-services.json."
                    return@OutlinedButton
                }
                isLoading = true
                googleSignInLauncher.launch(client.signInIntent)
            },
            enabled = !isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, UTHGrayMedium),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = UTHWhite,
                contentColor = UTHBlack
            )
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    color = UTHBlue,
                    strokeWidth = 2.dp
                )
            } else {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(22.dp)
                            .background(UTHGrayLight, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "G",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = UTHBlack
                        )
                    }
                    Text(
                        text = "Tiếp tục với Google",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            HorizontalDivider(modifier = Modifier.weight(1f), color = UTHGrayLight)
            Text(
                text = "hoặc",
                fontSize = 13.sp,
                color = UTHGray,
                modifier = Modifier.padding(horizontal = 12.dp)
            )
            HorizontalDivider(modifier = Modifier.weight(1f), color = UTHGrayLight)
        }

        Spacer(modifier = Modifier.height(12.dp))

        TextButton(
            onClick = onGuestContinue,
            enabled = !isLoading,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Dùng thử không cần tài khoản",
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = UTHBlue
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = buildAnnotatedString {
                append("Khi tiếp tục, bạn đồng ý với ")
                withStyle(SpanStyle(textDecoration = TextDecoration.Underline)) {
                    append("Điều khoản sử dụng")
                }
                append(" và ")
                withStyle(SpanStyle(textDecoration = TextDecoration.Underline)) {
                    append("Chính sách quyền riêng tư")
                }
                append(" của UTH Todo.")
            },
            fontSize = 11.sp,
            color = UTHGray,
            textAlign = TextAlign.Center,
            lineHeight = 16.sp,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))
    }
}

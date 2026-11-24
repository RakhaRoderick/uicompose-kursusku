package com.rakha.kursusku

import android.content.res.Configuration
import android.util.Patterns
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rakha.kursusku.ui.theme.KursuskuTheme

/**
 * Composable halaman pertama [LoginScreen].
 * Menampilkan formulir masuk akun dengan validasi format email, deteksi typo domain Gmail,
 * serta verifikasi kredensial terhadap akun terdaftar.
 */
@Composable
fun LoginScreen(
    registeredEmail: String,
    registeredPassword: String,
    loggedInUser: String,
    onNavigateToRegister: () -> Unit,
    onLoginSuccess: (String) -> Unit,
) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var passwordTerlihat by rememberSaveable { mutableStateOf(value = false) }
    var sudahSubmit by rememberSaveable { mutableStateOf(value = false) }
    var loginErrorMessage by rememberSaveable { mutableStateOf("") }

    val isDark = isSystemInDarkTheme()

    // Daftar typo domain Gmail umum yang sering tidak disengaja oleh pengguna
    val gmailTypos = listOf("@gamil.com", "@gmial.com", "@gmaill.com", "@gmail.co", "@gmail.con", "@gmail.cm", "@gnail.com")
    val emailTrimmed = email.trim().lowercase()
    val isGmailTypo = gmailTypos.any { emailTrimmed.endsWith(it) }
    val isEmailFormatInvalid = emailTrimmed.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(emailTrimmed).matches()

    val errorEmail = sudahSubmit && (isEmailFormatInvalid || isGmailTypo)
    val errorPassword = sudahSubmit && (password.length < 8)

    val formValid = (emailTrimmed.isNotEmpty() &&
            Patterns.EMAIL_ADDRESS.matcher(emailTrimmed).matches() &&
            !isGmailTypo &&
            password.length >= 8)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        // Header Halaman Login
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = "KursusKu",
                fontSize = 18.sp,
                color = MaterialTheme.colorScheme.secondary,
                fontWeight = FontWeight.ExtraBold,
            )
            Text(
                text = "Selamat Datang",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Text(
                text = "Masuk ke akunmu untuk melanjutkan pembelajaran",
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                fontSize = 14.sp,
            )
        }

        Spacer(modifier = Modifier.height(4.dp))

        // Card Formulir Login
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface,
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                // Input Email
                OutlinedTextField(
                    value = email,
                    onValueChange = {
                        email = it
                        loginErrorMessage = ""
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Email") },
                    placeholder = { Text("contoh@email.com") },
                    leadingIcon = {
                        Icon(
                            Icons.Filled.Email,
                            contentDescription = null,
                            tint = if (isDark) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary,
                        )
                    },
                    shape = RoundedCornerShape(14.dp),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    isError = errorEmail,
                    supportingText = {
                        if (sudahSubmit && isGmailTypo) {
                            Text("Typo terdeteksi! Gunakan domain @gmail.com")
                        } else if (sudahSubmit && isEmailFormatInvalid) {
                            Text("Masukkan alamat email yang valid")
                        }
                    },
                )

                // Input Kata Sandi
                OutlinedTextField(
                    value = password,
                    onValueChange = {
                        password = it
                        loginErrorMessage = ""
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Kata Sandi") },
                    leadingIcon = {
                        Icon(
                            Icons.Filled.Lock,
                            contentDescription = null,
                            tint = if (isDark) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary,
                        )
                    },
                    trailingIcon = {
                        IconButton(onClick = { passwordTerlihat = !passwordTerlihat }) {
                            Icon(
                                imageVector = if (passwordTerlihat) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                                contentDescription = if (passwordTerlihat) "Sembunyikan kata sandi" else "Tampilkan kata sandi",
                            )
                        }
                    },
                    shape = RoundedCornerShape(14.dp),
                    visualTransformation = if (passwordTerlihat) VisualTransformation.None else PasswordVisualTransformation(),
                    singleLine = true,
                    isError = errorPassword,
                    supportingText = { if (errorPassword) Text("Kata sandi minimal 8 karakter") },
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Tombol Masuk
                Button(
                    onClick = {
                        sudahSubmit = true
                        if (isGmailTypo) {
                            loginErrorMessage = "Typo terdeteksi! Gunakan domain @gmail.com"
                        } else if (!formValid) {
                            loginErrorMessage = "Mohon lengkapi email dan kata sandi dengan benar."
                        } else if (!email.trim().equals(registeredEmail.trim(), ignoreCase = true) || password != registeredPassword) {
                            loginErrorMessage = "Email atau kata sandi salah / belum terdaftar."
                        } else {
                            loginErrorMessage = ""
                            val username = if (email.trim().equals(registeredEmail.trim(), ignoreCase = true) && loggedInUser.isNotBlank()) {
                                loggedInUser
                            } else {
                                email.trim().substringBefore("@").ifBlank { "Pengguna" }
                            }
                            onLoginSuccess(username)
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp, pressedElevation = 6.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary,
                    ),
                ) {
                    Text(
                        text = "Masuk",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(vertical = 6.dp),
                    )
                }

                // Tampilan Pesan Error Validasi Akun Terdaftar
                if (loginErrorMessage.isNotEmpty()) {
                    Text(
                        text = loginErrorMessage,
                        color = MaterialTheme.colorScheme.error,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.align(Alignment.CenterHorizontally),
                    )
                }

                // TextButton untuk Pindah ke Halaman Registrasi
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    TextButton(onClick = onNavigateToRegister) {
                        Text(
                            text = "Belum punya akun? Daftar Sekarang",
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.secondary,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                }
            }
        }
    }
}

/**
 * Preview Mode Terang untuk [LoginScreen].
 */
@Preview(showBackground = true, name = "LoginScreen Light")
@Composable
fun LoginScreenPreviewLight() {
    KursuskuTheme(darkTheme = false) {
        LoginScreen(
            registeredEmail = "rakhadwi@gmail.com",
            registeredPassword = "12345678",
            loggedInUser = "Rakha",
            onNavigateToRegister = {},
            onLoginSuccess = {},
        )
    }
}

/**
 * Preview Mode Gelap untuk [LoginScreen].
 */
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES, name = "LoginScreen Dark")
@Composable
fun LoginScreenPreviewDark() {
    KursuskuTheme(darkTheme = true) {
        LoginScreen(
            registeredEmail = "rakhadwi@gmail.com",
            registeredPassword = "12345678",
            loggedInUser = "Rakha",
            onNavigateToRegister = {},
            onLoginSuccess = {},
        )
    }
}

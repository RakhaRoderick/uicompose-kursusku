package com.rakha.kursusku

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.rakha.kursusku.ui.theme.KursuskuTheme

/**
 * Enum class yang mendefinisikan rute halaman (screen) pada aplikasi KursusKu
 * untuk penerapan State-Based Navigation tanpa library navigasi eksternal.
 */
enum class AppScreen {
    LOGIN,
    REGISTER,
    HOME,
    DETAIL
}

/**
 * Activity utama aplikasi yang menjadi titik masuk (entry point).
 * Mengatur tema dasar [KursuskuTheme] dan menampilkan navigator utama [KursuskuApp].
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KursuskuTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    KursuskuApp()
                }
            }
        }
    }
}

/**
 * Root Composable function yang mengelola State-Based Navigation dan State Autentikasi aplikasi.
 * Menjaga state rute [currentScreen], pengguna aktif [loggedInUser], kredensial akun terdaftar
 * ([registeredEmail], [registeredPassword]), serta indeks kursus terpilih [selectedCourseIndex]
 * menggunakan [rememberSaveable] agar bertahan saat perubahan konfigurasi layar.
 */
@Composable
fun KursuskuApp() {
    var currentScreen by rememberSaveable { mutableStateOf(AppScreen.LOGIN) }
    var loggedInUser by rememberSaveable { mutableStateOf("") }

    // State Kredensial Akun Terdaftar (In-Memory Temporary State)
    var registeredEmail by rememberSaveable { mutableStateOf("") }
    var registeredPassword by rememberSaveable { mutableStateOf("12345678") }

    // Indeks kursus yang dipilih pada Dashboard untuk ditampilkan di CourseDetailScreen
    var selectedCourseIndex by rememberSaveable { mutableIntStateOf(0) }

    when (currentScreen) {
        AppScreen.LOGIN -> {
            LoginScreen(
                registeredEmail = registeredEmail,
                registeredPassword = registeredPassword,
                loggedInUser = loggedInUser,
                onNavigateToRegister = { currentScreen = AppScreen.REGISTER },
                onLoginSuccess = { username ->
                    loggedInUser = username
                    currentScreen = AppScreen.HOME
                },
            )
        }
        AppScreen.REGISTER -> {
            RegistrationScreen(
                onNavigateToLogin = { currentScreen = AppScreen.LOGIN },
                onRegistrationSuccess = { username, registeredEmailInput, registeredPasswordInput ->
                    loggedInUser = username
                    registeredEmail = registeredEmailInput.trim()
                    registeredPassword = registeredPasswordInput
                    currentScreen = AppScreen.HOME
                },
            )
        }
        AppScreen.HOME -> {
            HomeScreen(
                userName = if (loggedInUser.isBlank()) "Pengguna" else loggedInUser,
                courses = defaultCourses,
                onCourseClick = { index ->
                    selectedCourseIndex = index
                    currentScreen = AppScreen.DETAIL
                },
                onLogout = {
                    loggedInUser = ""
                    currentScreen = AppScreen.LOGIN
                },
            )
        }
        AppScreen.DETAIL -> {
            val selectedCourse = defaultCourses.getOrElse(selectedCourseIndex) { defaultCourses.first() }
            CourseDetailScreen(
                course = selectedCourse,
                onBack = { currentScreen = AppScreen.HOME },
            )
        }
    }
}

/**
 * Fungsi Preview Mode Terang (Light Mode) untuk Interactive Preview aplikasi.
 */
@Preview(showBackground = true, name = "Light Mode")
@Composable
fun KursuskuAppPreviewLight() {
    KursuskuTheme(darkTheme = false) {
        KursuskuApp()
    }
}

/**
 * Fungsi Preview Mode Gelap (Dark Mode) untuk Interactive Preview aplikasi.
 */
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES, name = "Dark Mode")
@Composable
fun KursuskuAppPreviewDark() {
    KursuskuTheme(darkTheme = true) {
        KursuskuApp()
    }
}
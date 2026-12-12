package com.rakha.kursusku

import android.content.res.Configuration
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rakha.kursusku.ui.theme.DarkSuccessContainer
import com.rakha.kursusku.ui.theme.DarkSuccessIcon
import com.rakha.kursusku.ui.theme.DarkSuccessText
import com.rakha.kursusku.ui.theme.KursuskuTheme
import com.rakha.kursusku.ui.theme.LightSuccessContainer
import com.rakha.kursusku.ui.theme.LightSuccessIcon
import com.rakha.kursusku.ui.theme.LightSuccessText

/**
 * Data class penampung informasi detail modul kursus pada [HomeScreen] dan [CourseDetailScreen].
 */
data class CourseItem(
    val title: String,
    val description: String,
    val modules: String,
    val level: String,
    val duration: String,
    val syllabus: List<String>,
    val status: String = "Tersedia",
)

/**
 * Daftar data statis (in-memory) modul kursus yang ditampilkan pada aplikasi KursusKu.
 */
val defaultCourses = listOf(
    CourseItem(
        title = "Android Jetpack Compose",
        description = "Membangun UI modern Android dengan pendekatan deklaratif yang efisien, responsif, dan bebas boilerplate XML.",
        modules = "12 Modul",
        level = "Menengah",
        duration = "6 Jam Belajar",
        syllabus = listOf(
            "Modul 1: Paradigma UI Deklaratif vs Imperatif XML",
            "Modul 2: Komponen Dasar Layout (Column, Row, Box, Card)",
            "Modul 3: State Management, remember & rememberSaveable",
            "Modul 4: State Hoisting & Unidirectional Data Flow (UDF)",
            "Modul 5: Implementasi 3-Tier UI State dengan Sealed Class",
        ),
    ),
    CourseItem(
        title = "Kotlin Fundamental",
        description = "Kuasai sintaks dasar, Null Safety, Object-Oriented Programming (OOP), dan Coroutine di Kotlin secara mendalam.",
        modules = "8 Modul",
        level = "Pemula",
        duration = "4 Jam Belajar",
        syllabus = listOf(
            "Modul 1: Variabel, Tipe Data & Null Safety",
            "Modul 2: Control Flow, Function & Lambda Expression",
            "Modul 3: Data Class, Sealed Class & Enum Class",
            "Modul 4: Pengenalan Asynchronous Programming dengan Coroutines",
        ),
    ),
    CourseItem(
        title = "Arsitektur MVVM & UDF",
        description = "Pola arsitektur aplikasi Android standar industri untuk memisahkan logika bisnis dan tampilan agar kode tetap bersih.",
        modules = "10 Modul",
        level = "Lanjutan",
        duration = "5 Jam Belajar",
        syllabus = listOf(
            "Modul 1: Prinsip Clean Architecture & Separation of Concerns",
            "Modul 2: ViewModel & Ketahanan Configuration Change",
            "Modul 3: StateFlow & Reactive UI Rendering",
            "Modul 4: Strategi Integrasi Local Database & REST API",
        ),
    ),
)

/**
 * Composable halaman keempat [CourseDetailScreen].
 * Menampilkan detail lengkap dari kartu kursus yang diklik pada Dashboard,
 * meliputi deskripsi, metadata kelas, daftar silabus, dan interaksi mulai belajar.
 */
@Composable
fun CourseDetailScreen(
    course: CourseItem,
    onBack: () -> Unit,
) {
    var sudahMulai by rememberSaveable(course.title) { mutableStateOf(false) }

    val isDark = isSystemInDarkTheme()
    val successContainer = if (isDark) DarkSuccessContainer else LightSuccessContainer
    val successText = if (isDark) DarkSuccessText else LightSuccessText
    val successIcon = if (isDark) DarkSuccessIcon else LightSuccessIcon

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        // Tombol Kembali ke Dashboard
        TextButton(
            onClick = onBack,
            modifier = Modifier.padding(start = 0.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Icon(
                    imageVector = Icons.Filled.ArrowBack,
                    contentDescription = "Kembali ke Beranda",
                    tint = MaterialTheme.colorScheme.secondary,
                )
                Text(
                    text = "Kembali ke Daftar Kursus",
                    color = MaterialTheme.colorScheme.secondary,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                )
            }
        }

        // Kartu Informasi Utama Kursus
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
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Card(
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    ),
                ) {
                    Text(
                        text = "${course.status} · ${course.level}",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    )
                }

                Text(
                    text = course.title,
                    fontSize = 24.sp,
                    lineHeight = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                )

                Text(
                    text = course.description,
                    fontSize = 14.sp,
                    lineHeight = 20.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    Text(
                        text = "📚 ${course.modules}",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    Text(
                        text = "⏱️ ${course.duration}",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.secondary,
                    )
                }
            }
        }

        // Kartu Daftar Silabus Materi
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface,
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(
                    text = "Silabus Pembelajaran",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                )

                course.syllabus.forEach { topic ->
                    Row(
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(18.dp),
                        )
                        Text(
                            text = topic,
                            fontSize = 13.sp,
                            lineHeight = 19.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f),
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        // Tombol Aksi Mulai Belajar
        Button(
            onClick = { sudahMulai = true },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
            ),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(vertical = 6.dp),
            ) {
                Icon(
                    imageVector = if (sudahMulai) Icons.Filled.CheckCircle else Icons.Filled.PlayArrow,
                    contentDescription = null,
                )
                Text(
                    text = if (sudahMulai) "Kelas Aktif — Sedang Dipelajari" else "Mulai Belajar Sekarang",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                )
            }
        }

        // Banner Konfirmasi Saat Kelas Dimulai
        AnimatedVisibility(
            visible = sudahMulai,
            enter = fadeIn() + expandVertically(),
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = successContainer),
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = null,
                        tint = successIcon,
                    )
                    Text(
                        text = "Sesi belajar untuk kelas ${course.title} telah dimulai!",
                        color = successText,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                    )
                }
            }
        }
    }
}

/**
 * Preview Mode Terang untuk [CourseDetailScreen].
 */
@Preview(showBackground = true, name = "CourseDetailScreen Light")
@Composable
fun CourseDetailScreenPreviewLight() {
    KursuskuTheme(darkTheme = false) {
        CourseDetailScreen(
            course = defaultCourses.first(),
            onBack = {},
        )
    }
}

/**
 * Preview Mode Gelap untuk [CourseDetailScreen].
 */
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES, name = "CourseDetailScreen Dark")
@Composable
fun CourseDetailScreenPreviewDark() {
    KursuskuTheme(darkTheme = true) {
        CourseDetailScreen(
            course = defaultCourses.first(),
            onBack = {},
        )
    }
}
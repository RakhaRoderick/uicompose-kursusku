# KursusKu — Aplikasi Android Modern dengan Jetpack Compose

Aplikasi mobile katalog dan pendaftaran kelas kursus berbasis **Kotlin**, **Jetpack Compose**, dan **Material Design 3**. Proyek ini dirancang untuk mendemonstrasikan arsitektur **Declarative UI**, **State Hoisting**, **3-Tier UI State (`Sealed Class`)**, serta **State-Based Navigation**.

---

## Anggota Kelompok
* **Mochamad Rakha D. A.** (123)
* **Muhammad Andita Amanullah** (020)
* **Adnan Buyung Cholilullah** (046)

---

## Struktur Halaman & Arsitektur Kode

Proyek dipecah secara modular di dalam package `com.rakha.kursusku`:

1. **`MainActivity.kt` (Entry Point & Router):** Mengatur `KursuskuTheme` serta navigasi berbasis state (`enum class AppScreen`: `LOGIN`, `REGISTER`, `HOME`, `DETAIL`) menggunakan `rememberSaveable`.
2. **`LoginScreen.kt` (Halaman Masuk):** Formulir autentikasi akun terdaftar dengan *toggle* visibilitas kata sandi dan validasi input.
3. **`RegistrationScreen.kt` (Halaman Pendaftaran — 3-Tier UI State):** Implementasi `sealed class RegistrationUiState` (`Idle`, `Loading`, `Result`), simulasi proses asinkron dengan `LaunchedEffect`, serta animasi banner `AnimatedVisibility`.
4. **`HomeScreen.kt` (Dashboard Kursus):** Menampilkan sapaan pengguna dinamis dan daftar kartu kelas kursus interaktif yang dapat diklik.
5. **`CourseDetailScreen.kt` (Halaman Detail Kursus):** Menampilkan deskripsi lengkap, tingkat kesulitan, estimasi durasi, silabus materi, dan status sesi belajar dari kartu kursus yang dipilih.

---

## Evaluasi & Revisi Pasca-Presentasi

Bagian ini mendokumentasikan jawaban teknis dan hasil pengujian atas masukan dosen penguji saat sesi presentasi:

### 1. Arsitektur Penyimpanan Data Akun (Temporary State vs Database)
* **Status Implementasi Saat Ini:** Aplikasi ini **belum menggunakan database persisten** (seperti SQLite/Room maupun server backend). Seluruh data kredensial akun (`registeredEmail`, `registeredPassword`) dan sesi login (`loggedInUser`) disimpan secara **sementara di memori (*In-Memory State*)** menggunakan **`rememberSaveable`** (`SavedInstanceState`).
* **Perilaku Data:**
  * Data **tetap aman dan tidak ter-reset** ketika terjadi perubahan konfigurasi perangkat (seperti rotasi layar dari *portrait* ke *landscape*).
  * Data **akan ter-reset** kembali ke kondisi awal apabila aplikasi ditutup paksa (*process death*) atau dihapus dari *Recent Apps*.
* **Alasan & Rencana Pengembangan:** Fokus utama proyek ini adalah pengujian *UI State Management* pada Jetpack Compose. Lapisan *state* telah dipisahkan secara modular sehingga siap diintegrasikan dengan **Jetpack Room (SQLite)** untuk penyimpanan lokal permanen atau **Firebase Authentication / REST API** pada tahap pengembangan berikutnya.

### 2. Pelonggaran Validasi Format Email (Penerimaan Input Acak/Bebas)
Berdasarkan instruksi pengujian saat presentasi, pembatasan format email (`Patterns.EMAIL_ADDRESS` dan pengecekan *typo* domain Gmail) pada `RegistrationScreen.kt` dan `LoginScreen.kt` telah dihapus agar sistem menerima input karakter acak/bebas selama kolom tidak kosong.

**Perbandingan Kode (*Before vs After*):**

```kotlin
// SEBELUM (Mematenkan pola email resmi Android)
val errorEmail = sudahSubmit && !Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()

// SESUDAH (Menerima format teks/email acak selama kolom diisi)
val errorEmail = sudahSubmit && email.trim().isEmpty()


## Urutan Langkah Commit & Push di Android Studio

1. **Apply Kode & Uji di Emulator:**
   * Tempelkan perubahan pada keempat file lama dan buat file `CourseDetailScreen.kt` serta `README.md`.
   * Jalankan aplikasi, uji daftar/login memakai teks acak (misalnya `tesbebas123`), lalu klik salah satu kartu kursus di Dashboard hingga terbuka halaman detailnya.
   * Ambil *screenshot* bukti uji coba dan simpan di folder `docs/uji-validasi-bebas.png` (opsional, agar muncul di GitHub).
2. **Buka Terminal Android Studio (`Alt + F12`)** dan jalankan perintah *commit* secara bertahap agar riwayat revisinya terbaca jelas oleh dosen:
   ```bash
   git add CourseDetailScreen.kt HomeScreen.kt MainActivity.kt
   git commit -m "feat(ui): add clickable course cards and CourseDetailScreen"

   git add LoginScreen.kt RegistrationScreen.kt

### Bukti Pengujian & Revisi Aplikasi

**1. Alur Autentikasi & Dashboard Baru**
<p float="left">
  <img src="docs/Tampilan Update Format Akun Bebas.jpg" width="220" />
  <img src="docs/Tampilan Update Login.jpg" width="220" />
  <img src="docs/Tampilan Dashboard Update.jpg" width="220" />
</p>

**2. Halaman Detail Tiap Kartu Kursus**
<p float="left">
  <img src="docs/CARD 1.jpg" width="220" />
  <img src="docs/CARD 2.jpg" width="220" />
  <img src="docs/CARD 3.jpg" width="220" />
</p>
   git commit -m "refactor(validation): allow arbitrary input on email field per lecturer review"

   git add README.md
   git commit -m "docs(readme): document in-memory storage architecture and validation test"

   git push origin main

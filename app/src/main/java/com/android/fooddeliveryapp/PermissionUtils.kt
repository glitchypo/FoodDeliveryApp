package com.android.fooddeliveryapp
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings

// PERMISSION UTILS
// Objek utilitas untuk membantu pengelolaan izin (permissions) di Android.
// Menggunakan pola object (Singleton) agar fungsi dapat dipanggil tanpa instansiasi.
object PermissionUtils {

    // Membuka halaman pengaturan aplikasi (App Settings).
    // Digunakan jika pengguna menolak izin secara permanen ("Don't ask again").
    // Satu-satunya cara mengaktifkan izin tersebut adalah meminta user menyalakannya secara manual.
    fun openAppSettings(context: Context) {
        val intent = Intent(
            Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
            // Menunjuk langsung ke paket aplikasi ini di dalam Settings
            Uri.fromParts("package", context.packageName, null)
        )
        // FLAG_ACTIVITY_NEW_TASK diperlukan karena kita memulai activity dari konteks aplikasi
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(intent)
    }

    // Mengonversi string konstanta Manifest.permission menjadi nama yang mudah dibaca.
    // Contoh: "android.permission.CAMERA" menjadi "Camera"
    // Digunakan untuk menampilkan pesan error atau dialog yang user-friendly.
    fun getPermissionName(permission: String): String {
        return when {
            permission.contains("CAMERA") -> "Camera"
            permission.contains("LOCATION") -> "Location"
            permission.contains("MICROPHONE") -> "Microphone"
            permission.contains("CONTACTS") -> "Contacts"
            else -> "Permission"
        }
    }
}
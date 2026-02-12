# Tugas 1 - Pengembangan Aplikasi Mobile

## Identitas Mahasiswa
- **Nama**: Ahmad Ali Mukti
- **NIM**: 123140155

## Deskripsi Project
Project ini merupakan aplikasi multiplatform yang dibangun menggunakan Kotlin Multiplatform Compose. Aplikasi ini dapat berjalan pada berbagai platform termasuk Android, Desktop (JVM), dan iOS.

## Screenshot Aplikasi

### Output Android
![Output Android](android.png)

### Output Desktop
![Output Desktop](desktop.png)

## Teknologi yang Digunakan
- Kotlin Multiplatform
- Compose Multiplatform
- Gradle

## Cara Menjalankan Aplikasi

### Android
```bash
./gradlew :composeApp:assembleDebug
```

### Desktop
```bash
./gradlew :composeApp:run
```

### iOS
```bash
./gradlew :composeApp:iosSimulatorArm64Test
```

## Struktur Project
```
Tugas1-123140155/
├── composeApp/          # Kode aplikasi utama
│   ├── src/
│   │   ├── androidMain/ # Kode khusus Android
│   │   ├── desktopMain/ # Kode khusus Desktop
│   │   ├── iosMain/     # Kode khusus iOS
│   │   └── commonMain/  # Kode yang dibagikan antar platform
├── android.png          # Screenshot output Android
├── desktop.png          # Screenshot output Desktop
└── README.md           # File ini
```

---
**Ahmad Ali Mukti - 123140155**


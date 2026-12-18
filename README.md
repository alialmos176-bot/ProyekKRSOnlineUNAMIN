# PROYEK MINI INTEGRASI PBO
## Layanan KRS Online UNAMIN

### 1. Identitas Proyek

- **Judul:** Layanan KRS Online UNAMIN
- **Mata Kuliah:** Pemrograman Berorientasi Objek (PBO)
- **Program Studi:** Teknik Informatika
- **Fakultas:** Teknik
- **Universitas:** Universitas Muhammadiyah Sorong
- **Bahasa Pemrograman:** Java 21
- **Build Tool:** Apache Maven
- **Unit Pengujian:** JUnit 5

### 2. Deskripsi Proyek

Layanan KRS Online UNAMIN merupakan aplikasi simulasi pengisian Kartu Rencana Studi (KRS) mahasiswa secara terintegrasi.

Aplikasi ini membantu menyimulasikan pemeriksaan tagihan UKT, pemeriksaan prasyarat mata kuliah, pemeriksaan dan pemesanan kuota kelas, pembayaran melalui beberapa bank, penyimpanan data KRS, serta pengiriman notifikasi kepada mahasiswa.

Proyek ini menerapkan pola desain **Facade** dan **Adapter** untuk mengintegrasikan beberapa layanan dengan antarmuka yang berbeda.

Seluruh layanan eksternal dalam proyek ini disimulasikan secara lokal dan tidak terhubung dengan sistem perbankan atau sistem akademik kampus yang sebenarnya.

### 3. Tujuan Proyek

1. Menerapkan Facade Pattern untuk mengatur proses pengisian KRS.
2. Menerapkan Adapter Pattern untuk mengintegrasikan layanan pembayaran dan notifikasi.
3. Menerapkan prinsip Open/Closed Principle melalui registry layanan.
4. Menggunakan JUnit 5 untuk menguji keberhasilan dan kegagalan proses.
5. Menerapkan penyamaran data sensitif pada keluaran log.

### 4. Design Pattern yang Digunakan

#### A. Facade Pattern

Class `KRSFacade` menjadi antarmuka utama yang mengatur urutan proses pengisian KRS.

Facade mengoordinasikan:
- Pemeriksaan tagihan UKT.
- Pemeriksaan prasyarat mata kuliah.
- Pemeriksaan dan pemesanan kuota kelas.
- Proses pembayaran.
- Penyimpanan data KRS.
- Pengiriman notifikasi.

Jika proses utama mengalami kegagalan, aplikasi menjalankan mekanisme rollback untuk mengembalikan perubahan yang telah dilakukan.

#### B. Adapter Pattern

Adapter digunakan untuk menyesuaikan layanan bank dan notifikasi yang memiliki antarmuka berbeda agar dapat digunakan melalui antarmuka Target yang seragam.

Target pembayaran:
- `PembayaranTarget`

Target notifikasi:
- `NotifikasiTarget`

Contoh Object Adapter:
- `BankBNIAdapter`
- `BankBRIAdapter`
- `BankMandiriAdapter`
- `BankDanamonAdapter`
- `WhatsAppAdapter`
- `SMSAdapter`
- `EmailAdapter`

#### C. Open/Closed Principle

Aplikasi menggunakan `RegistryLayanan` dengan struktur `Map` untuk mendaftarkan Adapter pembayaran dan notifikasi.

Layanan baru dapat ditambahkan melalui proses registrasi tanpa harus mengubah kode utama `KRSFacade`.

### 5. Fitur Aplikasi

- Pemeriksaan tagihan UKT.
- Pemeriksaan prasyarat mata kuliah.
- Pemeriksaan kuota kelas.
- Pemesanan dan pengembalian kuota.
- Simulasi pembayaran melalui BNI, BRI, Mandiri, dan Danamon.
- Simulasi notifikasi melalui WhatsApp, SMS, dan Email.
- Penyimpanan data KRS.
- Mekanisme rollback ketika proses gagal.
- Penyamaran informasi sensitif pada log.

### 6. Teknologi yang Digunakan

- Java 21
- Apache Maven 3.10.1
- JUnit 5
- Visual Studio Code
- PowerShell

### 7. Struktur Proyek

```text
ProyekKRSOnlineUNAMIN/
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   └── java/
    │       └── id/ac/unamin/krs/
    │           ├── KRSFacade.java
    │           ├── RegistryLayanan.java
    │           ├── PembayaranTarget.java
    │           ├── NotifikasiTarget.java
    │           ├── BankBNIAdapter.java
    │           ├── BankBRIAdapter.java
    │           ├── BankMandiriAdapter.java
    │           ├── BankDanamonAdapter.java
    │           ├── WhatsAppAdapter.java
    │           ├── SMSAdapter.java
    │           ├── EmailAdapter.java
    │           ├── Main.java
    │           └── ...
    └── test/
        └── java/
            └── id/ac/unamin/krs/
                └── KRSFacadeTest.java
```

### 8. Cara Menjalankan Aplikasi

Pastikan Java dan Maven sudah terpasang.

Buka terminal pada direktori proyek, kemudian jalankan:

```powershell
mvn clean verify
```

Untuk menjalankan aplikasi:

```powershell
mvn org.codehaus.mojo:exec-maven-plugin:3.5.0:java -Dexec.mainClass="id.ac.unamin.krs.Main"
```

### 9. Pengujian

Pengujian dilakukan menggunakan JUnit 5 melalui class `KRSFacadeTest`.

Lima skenario pengujian:
1. Pengisian KRS berhasil.
2. Pembayaran gagal dan kuota dikembalikan.
3. Kuota kelas penuh.
4. Mahasiswa belum melunasi UKT.
5. Pengujian Bank BRI Adapter.

Perintah pengujian:

```powershell
mvn clean test
```

Hasil pengujian terakhir:
- Jumlah pengujian: 5
- Failures: 0
- Errors: 0
- Skipped: 0
- Status: BUILD SUCCESS

### 10. Kesimpulan

Proyek Layanan KRS Online UNAMIN menerapkan Facade Pattern untuk mengoordinasikan proses pengisian KRS dan Adapter Pattern untuk mengintegrasikan layanan pembayaran serta notifikasi yang memiliki antarmuka berbeda.

Penggunaan registry mendukung penambahan layanan baru tanpa mengubah Facade. Pengujian menggunakan JUnit 5 menunjukkan bahwa skenario keberhasilan dan kegagalan utama dapat dijalankan sesuai rancangan.
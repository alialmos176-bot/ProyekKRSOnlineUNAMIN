# LAPORAN PROYEK MINI INTEGRASI
# LAYANAN KRS ONLINE UNAMIN
## Penerapan Facade Pattern dan Adapter Pattern

**Disusun untuk memenuhi tugas Mata Kuliah Pemrograman Berorientasi Objek (PBO)**

**Dosen Pengampu:**  
Ermin, S.Kom., M.Kom.

**Disusun oleh:**

Kelompok: [4]

1. [Hirza Ainina Zakia ]
2. [Alma Virjinia Mozra Ijie ]
3. [Muhammad Raihan Alkatiri ] 
 

**PROGRAM STUDI TEKNIK INFORMATIKA**  
**FAKULTAS TEKNIK**  
**UNIVERSITAS MUHAMMADIYAH SORONG**  
**2026**

---

# BAB I PENDAHULUAN

## 1.1 Latar Belakang

Perkembangan teknologi informasi mendorong perguruan tinggi untuk memanfaatkan sistem digital dalam mendukung kegiatan akademik. Salah satu kegiatan akademik yang membutuhkan pengelolaan secara terstruktur adalah pengisian Kartu Rencana Studi (KRS).

Proses pengisian KRS melibatkan beberapa tahapan, seperti pemeriksaan tagihan Uang Kuliah Tunggal (UKT), pemeriksaan prasyarat mata kuliah, pemeriksaan kuota kelas, pembayaran, penyimpanan data KRS, dan pengiriman notifikasi kepada mahasiswa.

Apabila setiap layanan tersebut memiliki cara kerja dan antarmuka yang berbeda, proses integrasi dapat menjadi lebih rumit. Oleh karena itu, diperlukan rancangan perangkat lunak yang mampu mengatur proses secara terpusat serta menyesuaikan antarmuka layanan yang berbeda.

Dalam proyek ini, dikembangkan simulasi Layanan KRS Online UNAMIN menggunakan bahasa pemrograman Java. Proyek menerapkan Facade Pattern untuk mengatur alur pengisian KRS dan Adapter Pattern untuk mengintegrasikan layanan pembayaran bank serta notifikasi.

Dengan penerapan kedua pola desain tersebut, diharapkan aplikasi menjadi lebih terstruktur, mudah dikembangkan, dan lebih mudah dipelihara.

## 1.2 Rumusan Masalah

Berdasarkan latar belakang tersebut, rumusan masalah dalam proyek ini adalah:

1. Bagaimana menerapkan Facade Pattern untuk mengatur proses pengisian KRS?
2. Bagaimana mengintegrasikan beberapa layanan bank yang memiliki antarmuka berbeda menggunakan Adapter Pattern?
3. Bagaimana menerapkan registry agar layanan baru dapat ditambahkan tanpa mengubah kode Facade?
4. Bagaimana memastikan proses pengisian KRS berjalan sesuai aturan melalui pengujian JUnit 5?

## 1.3 Tujuan

Tujuan dari proyek ini adalah:

1. Membuat simulasi aplikasi Layanan KRS Online UNAMIN menggunakan Java.
2. Menerapkan Facade Pattern untuk mengoordinasikan beberapa subsistem.
3. Menerapkan Adapter Pattern untuk menyeragamkan antarmuka layanan pembayaran dan notifikasi.
4. Menerapkan prinsip Open/Closed Principle melalui registry layanan.
5. Melakukan pengujian terhadap skenario keberhasilan dan kegagalan menggunakan JUnit 5.

## 1.4 Batasan Masalah

Agar pembahasan lebih terarah, proyek ini memiliki batasan sebagai berikut:

1. Aplikasi dibuat menggunakan Java 21 dan Apache Maven.
2. Layanan pembayaran bank dan notifikasi hanya berupa simulasi lokal.
3. Bank yang disimulasikan meliputi BNI, BRI, Mandiri, dan Danamon.
4. Kanal notifikasi yang disimulasikan meliputi WhatsApp, SMS, dan Email.
5. Pengujian dilakukan menggunakan JUnit 5.
6. Aplikasi tidak terhubung dengan sistem akademik atau layanan perbankan yang sebenarnya.
---

# BAB II LANDASAN TEORI

## 2.1 Pemrograman Berorientasi Objek

Pemrograman Berorientasi Objek (PBO) merupakan pendekatan pemrograman yang menggunakan objek sebagai dasar penyusunan program. Objek memiliki atribut dan perilaku yang menggambarkan suatu entitas.

Dalam proyek Layanan KRS Online UNAMIN, konsep PBO diterapkan melalui penggunaan class, object, interface, encapsulation, dan hubungan antarobjek. Setiap bagian program memiliki tanggung jawab masing-masing sehingga kode lebih terorganisasi.

## 2.2 Facade Pattern

Facade Pattern merupakan salah satu pola desain struktural yang menyediakan antarmuka sederhana untuk mengakses sekumpulan subsistem yang memiliki proses kompleks.

Dalam proyek ini, Facade Pattern diterapkan pada class `KRSFacade`. Class tersebut menjadi penghubung utama yang mengatur urutan proses pengisian KRS.

Subsistem yang dikoordinasikan meliputi:

1. `CekTagihanUKT` untuk memeriksa tagihan UKT.
2. `CekPrasyarat` untuk memeriksa prasyarat mata kuliah.
3. `CekKuotaKelas` untuk mengatur kuota kelas.
4. `PenyimpananKRS` untuk menyimpan data KRS.
5. `RegistryLayanan` untuk memperoleh layanan pembayaran dan notifikasi.

Dengan Facade Pattern, bagian utama aplikasi tidak perlu memanggil seluruh subsistem secara langsung dari class `Main`.

## 2.3 Adapter Pattern

Adapter Pattern merupakan pola desain struktural yang memungkinkan dua komponen dengan antarmuka berbeda bekerja bersama.

Pada proyek ini, setiap layanan bank mempunyai cara kerja yang berbeda. Untuk mengintegrasikannya, dibuat Adapter yang menerapkan interface `PembayaranTarget`.

Contoh Adapter pembayaran:

- `BankBNIAdapter`
- `BankBRIAdapter`
- `BankMandiriAdapter`
- `BankDanamonAdapter`

Selain pembayaran, Adapter juga diterapkan pada layanan notifikasi melalui interface `NotifikasiTarget`.

Contohnya:

- `WhatsAppAdapter`
- `SMSAdapter`
- `EmailAdapter`

Setiap Adapter bertugas menyesuaikan format pemanggilan dan hasil layanan lama agar sesuai dengan antarmuka yang digunakan aplikasi.

## 2.4 Object Adapter

Object Adapter merupakan bentuk penerapan Adapter Pattern yang menggunakan komposisi atau objek dari class lain.

Pada proyek ini, setiap Adapter menerima objek layanan lama melalui constructor. Sebagai contoh, `BankBRIAdapter` menerima objek `BankBRILegacy`.

Dengan cara tersebut, Adapter dapat menggunakan fungsi layanan lama tanpa harus mengubah implementasi class aslinya.

## 2.5 Open/Closed Principle

Open/Closed Principle merupakan salah satu prinsip SOLID yang menyatakan bahwa perangkat lunak sebaiknya terbuka untuk pengembangan, tetapi tertutup terhadap perubahan yang tidak diperlukan pada kode yang sudah ada.

Prinsip tersebut diterapkan melalui class `RegistryLayanan`, yang menggunakan struktur `Map` untuk menyimpan Adapter pembayaran dan notifikasi.

Sebagai contoh, layanan Bank Danamon dapat didaftarkan melalui registry dan dipilih ketika proses pengisian KRS dijalankan tanpa mengubah kode utama `KRSFacade`.

## 2.6 Unit Testing dengan JUnit 5

JUnit 5 merupakan framework pengujian Java yang digunakan untuk menguji fungsi program secara otomatis.

Pada proyek ini, JUnit 5 digunakan untuk memeriksa proses pengisian KRS dalam beberapa kondisi, baik berhasil maupun gagal.

Pengujian dilakukan terhadap keberhasilan pengisian KRS, kegagalan pembayaran, kuota kelas penuh, mahasiswa yang belum melunasi UKT, serta fungsi Bank BRI Adapter.

## 2.7 Mekanisme Rollback

Rollback merupakan proses pembatalan atau pengembalian perubahan ketika suatu proses mengalami kegagalan.

Pada proyek ini, `KRSFacade` menjalankan rollback ketika proses utama gagal setelah sebagian perubahan dilakukan.

Rollback yang diterapkan meliputi:

1. Menghapus data KRS apabila sudah tersimpan.
2. Membatalkan pembayaran apabila pembayaran sudah berhasil.
3. Mengembalikan kuota kelas yang sebelumnya telah dipesan.

Mekanisme ini bertujuan menjaga agar data dan proses pengisian KRS tetap konsisten ketika terjadi kegagalan.
### 2.8 Contoh Penerapan Adapter Pattern pada Java Development Kit (JDK)

Adapter Pattern juga diterapkan dalam pustaka standar Java Development Kit (JDK). Salah satu contohnya adalah kelas `InputStreamReader` yang digunakan untuk menghubungkan `InputStream` dengan `Reader`.

`InputStream` bekerja dengan membaca data dalam bentuk byte, sedangkan `Reader` digunakan untuk membaca data dalam bentuk karakter. Kedua kelas tersebut memiliki cara kerja dan jenis data yang berbeda. `InputStreamReader` berperan sebagai adapter yang mengubah aliran byte menjadi aliran karakter sehingga dapat digunakan oleh program yang membutuhkan objek bertipe `Reader`.

Contohnya, `FileInputStream` dapat digunakan untuk membaca file dalam bentuk byte, kemudian dibungkus menggunakan `InputStreamReader` agar data dapat dibaca sebagai karakter. Penggunaan charset juga memungkinkan proses pembacaan karakter dilakukan dengan pengkodean yang ditentukan.

Contoh sederhana:

```java
InputStream input = new FileInputStream("data.txt");
Reader reader = new InputStreamReader(input, StandardCharsets.UTF_8);
```

Pada contoh tersebut, `FileInputStream` berperan sebagai penyedia data byte, sedangkan `InputStreamReader` menjadi penghubung agar data dapat digunakan melalui antarmuka `Reader`.

Contoh ini menunjukkan bahwa Adapter Pattern membantu menghubungkan dua antarmuka yang berbeda tanpa harus mengubah kelas yang sudah tersedia. Prinsip yang sama diterapkan dalam proyek Layanan KRS Online UNAMIN, yaitu menghubungkan antarmuka layanan pembayaran dan notifikasi dengan implementasi layanan simulasi yang memiliki cara kerja berbeda.
# BAB III
# ANALISIS DAN PERANCANGAN SISTEM

## 3.1 Analisis Kebutuhan Sistem

Aplikasi Layanan KRS Online UNAMIN dirancang untuk membantu proses pengisian Kartu Rencana Studi (KRS) mahasiswa secara terstruktur. Sistem menggabungkan beberapa proses, yaitu pemeriksaan tagihan UKT, pemeriksaan prasyarat mata kuliah, pemeriksaan kuota kelas, pembayaran, penyimpanan data KRS, dan pengiriman notifikasi.

### 3.1.1 Kebutuhan Fungsional

Kebutuhan fungsional sistem meliputi:

1. Sistem dapat memeriksa status pembayaran UKT mahasiswa.
2. Sistem dapat memeriksa prasyarat mata kuliah.
3. Sistem dapat memeriksa dan memesan kuota kelas.
4. Sistem dapat memproses pembayaran melalui bank yang terdaftar.
5. Sistem dapat menyimpan data KRS mahasiswa.
6. Sistem dapat mengirimkan notifikasi melalui WhatsApp, SMS, atau Email.
7. Sistem dapat membatalkan proses yang telah berhasil apabila terjadi kegagalan pada tahapan utama.

### 3.1.2 Kebutuhan Nonfungsional

Kebutuhan nonfungsional sistem meliputi:

1. Sistem dikembangkan menggunakan bahasa pemrograman Java.
2. Pengelolaan proyek menggunakan Apache Maven.
3. Pengujian menggunakan JUnit 5.
4. Sistem menggunakan antarmuka berbasis console.
5. Data sensitif seperti nomor telepon, NIM, dan nomor Virtual Account tidak ditampilkan secara lengkap pada log.
6. Struktur program dibuat modular agar mudah dikembangkan dan dipelihara.

## 3.2 Arsitektur Sistem

Aplikasi menerapkan dua pola desain utama, yaitu Facade Pattern dan Adapter Pattern.

Facade Pattern diterapkan melalui class `KRSFacade`. Class ini menjadi penghubung utama antara pengguna dengan subsistem yang menjalankan proses pengisian KRS.

Adapter Pattern diterapkan melalui beberapa class adapter yang menghubungkan interface target dengan layanan lama atau legacy. Dengan demikian, layanan yang memiliki cara kerja berbeda tetap dapat digunakan melalui interface yang seragam.

Sistem juga memiliki class `RegistryLayanan` yang menyimpan daftar layanan pembayaran dan notifikasi menggunakan struktur data Map.

Komponen utama sistem adalah:

1. `KRSFacade`: mengatur urutan seluruh proses pengisian KRS.
2. `CekTagihanUKT`: memeriksa status tagihan UKT mahasiswa.
3. `CekPrasyarat`: memeriksa prasyarat mata kuliah.
4. `CekKuotaKelas`: memeriksa dan memesan kuota kelas.
5. `PembayaranTarget`: interface untuk layanan pembayaran.
6. `NotifikasiTarget`: interface untuk layanan notifikasi.
7. `RegistryLayanan`: mendaftarkan dan menyediakan layanan yang tersedia.
8. `PenyimpananKRS`: menyimpan data KRS.
9. Class adapter bank dan notifikasi: menghubungkan interface target dengan layanan legacy.

## 3.3 Alur Proses Pengisian KRS

Proses pengisian KRS dilakukan melalui tahapan berikut:

1. Mahasiswa memasukkan data mahasiswa dan mata kuliah yang akan diambil.
2. `KRSFacade` memeriksa status pembayaran UKT.
3. Sistem memeriksa prasyarat setiap mata kuliah.
4. Sistem memeriksa ketersediaan kuota dan memesan tempat pada setiap kelas.
5. `KRSFacade` mengambil layanan pembayaran dari `RegistryLayanan`.
6. Adapter bank memproses pembayaran melalui layanan legacy.
7. Jika pembayaran berhasil, data KRS disimpan.
8. Sistem mengambil layanan notifikasi dari registry.
9. Adapter notifikasi mengirimkan informasi hasil pengisian KRS.
10. Sistem menampilkan status keberhasilan proses kepada mahasiswa.

Apabila terjadi kegagalan pada tahapan utama, sistem menjalankan mekanisme rollback untuk membatalkan perubahan yang sudah dilakukan.

### 3.4 Diagram Kelas

Diagram kelas menggambarkan struktur aplikasi KRS Online UNAMIN serta hubungan antar kelas yang menerapkan Facade Pattern dan Adapter Pattern.

Kelas `KRSFacade` berperan sebagai pusat layanan yang mengoordinasikan pemeriksaan UKT, prasyarat mata kuliah, kuota kelas, pembayaran, penyimpanan KRS, dan pengiriman notifikasi. Kelas `RegistryLayanan` digunakan untuk mendaftarkan dan mengambil Adapter pembayaran maupun notifikasi.

Interface `PembayaranTarget` diterapkan oleh `BankBNIAdapter`, `BankBRIAdapter`, `BankMandiriAdapter`, dan `BankDanamonAdapter`. Sementara itu, interface `NotifikasiTarget` diterapkan oleh `WhatsAppAdapter`, `SMSAdapter`, dan `EmailAdapter`.

Setiap Adapter menghubungkan interface target dengan layanan legacy atau gateway yang sesuai. Dengan demikian, `KRSFacade` dapat menggunakan layanan pembayaran dan notifikasi melalui interface yang seragam tanpa harus bergantung langsung pada perbedaan implementasi masing-masing layanan.

**&#x20;Diagram Kelas Aplikasi KRS Online UNAMIN**

```mermaid
classDiagram
direction TB

class KRSFacade {
  -CekTagihanUKT cekUKT
  -CekPrasyarat cekPrasyarat
  -CekKuotaKelas cekKuota
  -PenyimpananKRS penyimpanan
  -RegistryLayanan registry
  +isiKRS(mahasiswa, mataKuliah, namaBank, namaKanal, tujuanNotifikasi) HasilKRS
}

class RegistryLayanan {
  -Map daftarBank
  -Map daftarNotifikasi
  +daftarkanBank(nama, adapter)
  +ambilBank(nama) PembayaranTarget
  +daftarkanNotifikasi(nama, adapter)
  +ambilNotifikasi(nama) NotifikasiTarget
}

class PembayaranTarget {
  <<interface>>
  +bayar(tagihan) HasilPembayaran
  +batalkan(kodeTransaksi) boolean
  +namaBank() String
}

class NotifikasiTarget {
  <<interface>>
  +kirim(tujuan, pesan)
  +namaKanal() String
}

class BankBNIAdapter
class BankBRIAdapter
class BankMandiriAdapter
class BankDanamonAdapter
class WhatsAppAdapter
class SMSAdapter
class EmailAdapter

class BankBNILegacy
class BankBRILegacy
class BankMandiriLegacy
class BankDanamonLegacy
class GatewayWhatsApp
class GatewaySMS
class GatewayEmail

class CekTagihanUKT
class CekPrasyarat
class CekKuotaKelas
class PenyimpananKRS
class Mahasiswa
class MataKuliah
class TagihanUKT
class HasilPembayaran
class HasilKRS
class KRS

PembayaranTarget <|.. BankBNIAdapter
PembayaranTarget <|.. BankBRIAdapter
PembayaranTarget <|.. BankMandiriAdapter
PembayaranTarget <|.. BankDanamonAdapter

NotifikasiTarget <|.. WhatsAppAdapter
NotifikasiTarget <|.. SMSAdapter
NotifikasiTarget <|.. EmailAdapter

BankBNIAdapter --> BankBNILegacy
BankBRIAdapter --> BankBRILegacy
BankMandiriAdapter --> BankMandiriLegacy
BankDanamonAdapter --> BankDanamonLegacy

WhatsAppAdapter --> GatewayWhatsApp
SMSAdapter --> GatewaySMS
EmailAdapter --> GatewayEmail

KRSFacade --> CekTagihanUKT
KRSFacade --> CekPrasyarat
KRSFacade --> CekKuotaKelas
KRSFacade --> PenyimpananKRS
KRSFacade --> RegistryLayanan
RegistryLayanan --> PembayaranTarget
RegistryLayanan --> NotifikasiTarget
KRSFacade --> Mahasiswa
KRSFacade --> MataKuliah
KRSFacade --> HasilKRS
KRSFacade --> KRS
```


Dokumentasi class diagram disimpan pada:

`docs/diagram/class-diagram.md`

### 3.5 Diagram Sekuen

Diagram sekuen menggambarkan urutan komunikasi antara mahasiswa, `KRSFacade`, komponen pemeriksaan, Adapter pembayaran, layanan legacy, penyimpanan KRS, dan Adapter notifikasi ketika mahasiswa melakukan pengisian KRS.

Proses dimulai ketika mahasiswa memanggil metode `isiKRS()` pada `KRSFacade`. Selanjutnya, Facade memeriksa tagihan UKT, memvalidasi prasyarat mata kuliah, dan memesan kuota setiap mata kuliah. Setelah pemeriksaan berhasil, Facade mengambil Adapter bank melalui `RegistryLayanan` untuk memproses pembayaran.

Adapter bank meneruskan permintaan pembayaran kepada layanan legacy yang sesuai. Jika pembayaran berhasil, data KRS disimpan. Setelah itu, Facade mengambil Adapter notifikasi dan mengirimkan pemberitahuan kepada mahasiswa. Proses berakhir dengan hasil pengisian KRS berhasil.

**&#x20;Diagram Sekuen Proses Pengisian KRS**

```mermaid
sequenceDiagram
    actor M as Mahasiswa
    participant F as KRSFacade
    participant U as CekTagihanUKT
    participant P as CekPrasyarat
    participant Q as CekKuotaKelas
    participant R as RegistryLayanan
    participant A as BankAdapter
    participant B as BankLegacy
    participant S as PenyimpananKRS
    participant N as NotifikasiAdapter

    M->>F: isiKRS(data mahasiswa, mata kuliah)
    F->>U: periksa(mahasiswa)
    U-->>F: Data tagihan UKT

    F->>P: periksa(mahasiswa, mata kuliah)
    P-->>F: Prasyarat valid

    loop Setiap mata kuliah
        F->>Q: pesan(mata kuliah)
        Q-->>F: Kuota berhasil dipesan
    end

    F->>R: ambilBank(namaBank)
    R-->>F: PembayaranTarget

    F->>A: bayar(tagihan)
    A->>B: Proses pembayaran
    B-->>A: Hasil pembayaran
    A-->>F: HasilPembayaran berhasil

    F->>S: simpan(data KRS)
    S-->>F: Data berhasil disimpan

    F->>R: ambilNotifikasi(namaKanal)
    R-->>F: NotifikasiTarget

    F->>N: kirim(tujuan, pesan)
    N-->>F: Notifikasi dikirim

    F-->>M: Pengisian KRS berhasil
```



Dokumentasi sequence diagram disimpan pada:

`docs/diagram/sequence-diagram.md`

## 3.6 Penerapan Open/Closed Principle

Open/Closed Principle diterapkan melalui penggunaan `RegistryLayanan` yang menyimpan layanan pembayaran berdasarkan nama bank.

Dengan pendekatan ini, layanan pembayaran baru dapat ditambahkan melalui pembuatan class adapter baru dan pendaftaran adapter tersebut ke registry. `KRSFacade` tetap menggunakan interface `PembayaranTarget`, sehingga tidak perlu diubah hanya karena ada penambahan penyedia pembayaran.

Sebagai contoh, aplikasi mendaftarkan adapter Bank Danamon dan memilihnya sebagai layanan pembayaran. Penambahan tersebut dilakukan tanpa mengubah kode utama `KRSFacade`.

## 3.7 Mekanisme Rollback

Mekanisme rollback digunakan untuk menjaga konsistensi data ketika proses pengisian KRS mengalami kegagalan.

Apabila terjadi kegagalan setelah kuota kelas dipesan atau pembayaran berhasil dilakukan, sistem berusaha mengembalikan kondisi sebelumnya melalui beberapa tindakan:

1. Menghapus data KRS yang sudah tersimpan apabila penyimpanan telah dilakukan.
2. Membatalkan transaksi pembayaran apabila pembayaran sudah berhasil.
3. Mengembalikan kuota kelas yang sebelumnya telah dipesan.

Pengembalian kuota dilakukan berdasarkan urutan terbalik dari proses pemesanan. Dengan mekanisme tersebut, sistem dapat mengurangi risiko perubahan data yang tidak konsisten.

Pengiriman notifikasi diperlakukan sebagai proses nonkritis. Jika notifikasi gagal dikirim setelah KRS berhasil disimpan, status KRS tetap berhasil dan sistem menampilkan peringatan bahwa notifikasi tidak berhasil dikirim.
# BAB IV
# IMPLEMENTASI DAN PENGUJIAN SISTEM

## 4.1 Implementasi Sistem

Aplikasi Layanan KRS Online UNAMIN dikembangkan menggunakan bahasa pemrograman Java dengan pengelolaan proyek menggunakan Apache Maven. Program dijalankan melalui terminal atau console.

Implementasi sistem dibagi menjadi beberapa bagian, yaitu subsistem pemeriksaan akademik, layanan pembayaran, layanan notifikasi, pengelolaan data KRS, serta class utama yang mengatur jalannya aplikasi.

Class `Main` digunakan sebagai titik awal program. Pada class tersebut, layanan pembayaran dan notifikasi didaftarkan ke dalam `RegistryLayanan`, kemudian objek `KRSFacade` digunakan untuk menjalankan proses pengisian KRS.

## 4.2 Implementasi Facade Pattern

Facade Pattern diterapkan pada class `KRSFacade`. Class ini menyediakan satu pintu akses untuk menjalankan proses pengisian KRS yang melibatkan beberapa subsistem.

Dengan adanya Facade, pengguna tidak perlu memanggil setiap subsistem secara langsung. Seluruh urutan pemeriksaan, pembayaran, penyimpanan, dan notifikasi dikoordinasikan oleh satu class.

Penerapan ini membuat kode utama lebih terstruktur, mudah digunakan, dan mengurangi ketergantungan pengguna terhadap detail proses internal.

## 4.3 Implementasi Adapter Pattern

Adapter Pattern digunakan untuk menyatukan layanan pembayaran dan notifikasi yang memiliki cara kerja berbeda.

#### 4.3.1 Adapter Pembayaran Bank

Aplikasi menyediakan empat Adapter pembayaran, yaitu `BankBNIAdapter`, `BankBRIAdapter`, `BankMandiriAdapter`, dan `BankDanamonAdapter`. Keempat Adapter mengimplementasikan interface `PembayaranTarget` sehingga dapat digunakan melalui metode yang seragam, meskipun setiap layanan bank legacy memiliki cara pemanggilan dan format hasil yang berbeda.

1. **BankBNIAdapter**

   Adapter ini menerjemahkan data `TagihanUKT` menjadi nomor virtual account dan nominal pembayaran bertipe `long`, kemudian meneruskannya melalui metode `bayarVA()` milik `BankBNILegacy`. Hasil berupa kode `"00"` diterjemahkan menjadi pembayaran berhasil, sedangkan kode lainnya diterjemahkan menjadi pembayaran ditolak. Proses pembatalan menggunakan metode `reversal()` dan memeriksa kode hasil `"00"`.

2. **BankBRIAdapter**

   Adapter ini menerjemahkan data tagihan menjadi objek `Map<String, String>` dengan atribut `virtual_account` dan `amount`. Data tersebut dikirim melalui metode `prosesPembayaran()` milik `BankBRILegacy`. Adapter menerjemahkan nilai status `"SUCCESS"` menjadi status berhasil dan mengambil nomor referensi serta pesan dari hasil layanan. Pembatalan pembayaran diteruskan melalui metode `batalkanPembayaran()`.

3. **BankMandiriAdapter**

   Adapter ini menerjemahkan data tagihan menjadi tiga parameter, yaitu NIM, nomor virtual account, dan jumlah pembayaran dalam satuan sen. Konversi nominal dilakukan menggunakan `movePointRight(2)` sebelum dikirim melalui metode `pay()` milik `BankMandiriLegacy`. Nilai hasil `1` diterjemahkan sebagai pembayaran berhasil. Pembatalan dilakukan melalui metode `cancel()`.

4. **BankDanamonAdapter**

   Adapter ini menerjemahkan data tagihan menjadi nomor virtual account dan nominal bertipe `long`, kemudian meneruskannya melalui metode `transfer()` milik `BankDanamonLegacy`. Nilai hasil `1` diterjemahkan menjadi pembayaran berhasil, sedangkan nilai lainnya menjadi pembayaran gagal. Pembatalan transaksi menggunakan metode `reversal()`.

Dengan adanya keempat Adapter tersebut, perbedaan metode pemanggilan, parameter, tipe data, dan kode hasil dari setiap layanan bank dapat disesuaikan ke dalam interface `PembayaranTarget`. Facade tidak perlu menangani perbedaan teknis masing-masing bank secara langsung.



#### 4.3.2 Adapter Notifikasi

Aplikasi menyediakan tiga Adapter notifikasi, yaitu `WhatsAppAdapter`, `SMSAdapter`, dan `EmailAdapter`. Ketiganya mengimplementasikan interface `NotifikasiTarget` yang menyediakan metode `kirim(tujuan, pesan)` dan `namaKanal()`. Meskipun menggunakan interface yang sama, setiap Adapter memiliki cara pemanggilan gateway yang berbeda.

1. **WhatsAppAdapter**

   Adapter ini meneruskan parameter tujuan dan pesan melalui metode `sendMessage()` milik `GatewayWhatsApp`. Hasil pengiriman berupa nilai boolean. Jika hasilnya `false`, Adapter melempar `IllegalStateException` dengan pesan bahwa notifikasi WhatsApp gagal dikirim.

2. **SMSAdapter**

   Adapter ini meneruskan tujuan dan isi pesan melalui metode `kirimSMS()` milik `GatewaySMS`. Hasil pengiriman berupa kode teks. Kode `"200"` dianggap sebagai pengiriman berhasil, sedangkan kode lainnya menyebabkan `IllegalStateException`.

3. **EmailAdapter**

   Adapter ini meneruskan tujuan, subjek, dan isi pesan melalui metode `send()` milik `GatewayEmail`. Subjek email ditetapkan menjadi `"Informasi KRS Online UNAMIN"`, sedangkan isi pesan diterima dari parameter metode `kirim()`.

Ketiga Adapter tersebut menerjemahkan perbedaan nama metode, parameter, dan mekanisme hasil pengiriman dari masing-masing gateway ke dalam interface `NotifikasiTarget`. Dengan demikian, komponen utama aplikasi dapat mengirimkan notifikasi tanpa perlu mengetahui detail pemanggilan setiap gateway.


## 4.4 Implementasi Open/Closed Principle

Penerapan Open/Closed Principle ditunjukkan melalui `RegistryLayanan`. Registry menggunakan struktur data `Map` untuk menyimpan layanan berdasarkan nama penyedia.

Dalam demonstrasi aplikasi, adapter Bank Danamon didaftarkan dan dipilih sebagai metode pembayaran. Penambahan layanan tersebut tidak membutuhkan perubahan pada class `KRSFacade`, karena Facade hanya berinteraksi dengan interface `PembayaranTarget`.

## 4.5 Implementasi Keamanan Data

Sistem menerapkan penyamaran data sensitif pada keluaran log. Nomor Virtual Account, NIM, dan nomor telepon tidak ditampilkan secara lengkap.

Contohnya, nomor telepon ditampilkan dalam bentuk tersamarkan seperti `******890`. Penyamar­an ini bertujuan mengurangi paparan informasi pribadi pada keluaran program.

## 4.6 Pengujian Sistem

Pengujian dilakukan menggunakan JUnit 5 untuk memastikan setiap proses utama berjalan sesuai kebutuhan.

Pengujian yang dilakukan meliputi:

1. Pengujian pengisian KRS ketika seluruh proses berhasil.
2. Pengujian ketika pembayaran gagal dan kuota harus dikembalikan.
3. Pengujian ketika kuota kelas penuh.
4. Pengujian ketika mahasiswa belum melunasi UKT.
5. Pengujian unit pada `BankBRIAdapter`.

### 4.6.1 Hasil Pengujian

Berdasarkan hasil menjalankan perintah `mvn clean test`, diperoleh hasil sebagai berikut:

| Keterangan | Hasil |
|---|---:|
| Jumlah pengujian | 5 |
| Pengujian berhasil | 5 |
| Pengujian gagal | 0 |
| Error | 0 |
| Dilewati | 0 |
| Status | BUILD SUCCESS |

Hasil tersebut menunjukkan bahwa seluruh skenario pengujian yang dibuat berhasil dijalankan.

## 4.7 Hasil Implementasi Program

Program dijalankan menggunakan perintah Maven. Pada demonstrasi, aplikasi berhasil menjalankan pemeriksaan kuota, memproses pembayaran melalui Bank BNI, menyimpan data KRS, dan mengirimkan notifikasi melalui WhatsApp.

Contoh keluaran program:

```text
Kuota berhasil dipesan untuk IF301
Kuota berhasil dipesan untuk IF302
BNI memproses pembayaran VA ********
Data KRS berhasil disimpan.
WhatsApp terkirim ke nomor: ******890

Status: BERHASIL
Jumlah KRS tersimpan: 1
Sisa kuota IF301: 1
Sisa kuota IF302: 0
```

Keluaran tersebut menunjukkan bahwa proses pengisian KRS berhasil diselesaikan dan data tersimpan sesuai hasil demonstrasi.
## 4.8 Dokumentasi Struktur Proyek

Gambar berikut memperlihatkan susunan folder dan file aplikasi Layanan KRS Online UNAMIN yang dikembangkan menggunakan Java dan Maven.

**Gambar 4.1 Struktur Proyek**

![Gambar 4.1 Struktur Proyek](../../screenshots/01-struktur-proyek.png)

## 4.9 Dokumentasi Pengujian JUnit 5

Gambar berikut memperlihatkan hasil pengujian otomatis menggunakan JUnit 5. Seluruh lima skenario pengujian berhasil dijalankan tanpa kegagalan.

**Gambar 4.2 Hasil Pengujian JUnit 5**

![Gambar 4.2 Hasil Pengujian JUnit 5](../../screenshots/02-pengujian-junit.png)

## 4.10 Dokumentasi Verifikasi Maven

Gambar berikut memperlihatkan hasil verifikasi proyek menggunakan Apache Maven. Hasil BUILD SUCCESS menunjukkan bahwa proses verifikasi berhasil diselesaikan.

**Gambar 4.3 Hasil Verifikasi Maven**

![Gambar 4.3 Hasil Verifikasi Maven](../../screenshots/03-verifikasi-maven.png)

## 4.11 Dokumentasi Demonstrasi Aplikasi

Gambar berikut memperlihatkan aplikasi ketika dijalankan. Sistem berhasil memeriksa kuota, memproses pembayaran melalui Bank BNI, menyimpan data KRS, dan mengirimkan notifikasi melalui WhatsApp.

**Gambar 4.4 Hasil Demonstrasi Aplikasi**

![Gambar 4.4 Hasil Demonstrasi Aplikasi](../../screenshots/04-demonstrasi-aplikasi.png)
# BAB V
# PENUTUP

## 5.1 Kesimpulan

Berdasarkan hasil perancangan, implementasi, dan pengujian aplikasi Layanan KRS Online UNAMIN, dapat disimpulkan bahwa:

1. Aplikasi berhasil menerapkan Facade Pattern melalui class `KRSFacade` untuk mengatur beberapa proses pengisian KRS dalam satu akses utama.
2. Adapter Pattern berhasil diterapkan untuk menghubungkan layanan pembayaran bank dan notifikasi yang memiliki cara kerja berbeda melalui interface yang seragam.
3. Open/Closed Principle diterapkan melalui `RegistryLayanan`, sehingga layanan baru dapat didaftarkan tanpa mengubah kode utama Facade.
4. Mekanisme rollback digunakan untuk mengembalikan perubahan ketika proses utama mengalami kegagalan.
5. Pengujian menggunakan JUnit 5 menunjukkan bahwa lima skenario pengujian berhasil dijalankan tanpa kegagalan.

Dengan demikian, aplikasi ini telah memenuhi tujuan utama proyek, yaitu menerapkan pola desain Facade dan Adapter dalam simulasi layanan pengisian KRS secara terstruktur.

## 5.2 Saran

Pengembangan aplikasi selanjutnya dapat dilakukan dengan beberapa cara, antara lain:

1. Mengembangkan antarmuka berbasis web agar lebih mudah digunakan oleh mahasiswa.
2. Menggunakan basis data untuk menyimpan data mahasiswa, mata kuliah, pembayaran, dan KRS secara permanen.
3. Mengintegrasikan layanan pembayaran dan notifikasi dengan layanan eksternal yang sesungguhnya apabila tersedia izin dan fasilitas yang diperlukan.
4. Menambahkan pengujian untuk skenario kegagalan lainnya agar keandalan sistem semakin baik.

## 5.3 Refleksi Nilai Al-Qur'an

Pembuatan aplikasi ini dapat dikaitkan dengan nilai kerja sama dan tolong-menolong dalam kebaikan sebagaimana terkandung dalam QS. Al-Ma'idah ayat 2.

Dalam pengerjaan proyek, setiap anggota kelompok memiliki tanggung jawab untuk menyelesaikan bagian tugasnya dan saling membantu agar seluruh komponen dapat terintegrasi dengan baik.

Nilai tersebut mengajarkan bahwa kerja sama harus dilakukan untuk tujuan yang baik, dengan tanggung jawab, kejujuran, dan saling menghargai. Prinsip ini juga diterapkan dalam pengembangan perangkat lunak melalui pembagian tugas, komunikasi, pengujian, dan pemeriksaan hasil pekerjaan bersama.
### 5.4 Tabel Kontribusi Anggota Kelompok

| No. | Nama Anggota | Kontribusi dan Tanggung Jawab | Persentase |
|---|---|---|---:|
| 1 | Alma Virjinia Mozra Ijie | Mengoordinasikan pengerjaan proyek, mengembangkan sebagian besar implementasi program, mengintegrasikan komponen Facade dan Adapter, serta menyusun laporan akhir. | 60% |
| 2 | Hirza Ainina Zakia | Membantu proses pengujian aplikasi, memeriksa hasil program, menyiapkan dokumentasi dan tangkapan layar, serta membantu penyusunan laporan. | 20% |
| 3 | Muhammad Raihan Alkatiri | Membantu perancangan diagram kelas dan diagram sekuen, memeriksa struktur kode, membantu dokumentasi proyek, serta menyiapkan demonstrasi aplikasi. | 20% |
| | **Total** | | **100%** |

Pembagian kontribusi tersebut menunjukkan porsi keterlibatan setiap anggota dalam penyelesaian proyek Layanan KRS Online UNAMIN.
# DAFTAR PUSTAKA

1. Gamma, E., Helm, R., Johnson, R., dan Vlissides, J. (1994). *Design Patterns: Elements of Reusable Object-Oriented Software*. Addison-Wesley.

2. Oracle. *Java Platform, Standard Edition 21 API Specification: InputStreamReader*. https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/io/InputStreamReader.html

3. JUnit Team. *JUnit 5 User Guide*. https://junit.org/junit5/docs/current/user-guide/
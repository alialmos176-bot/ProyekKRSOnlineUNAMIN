# Contoh Penerapan Adapter Pattern pada JDK

## 1. Pengertian

Salah satu contoh penerapan konsep Adapter dalam Java Development Kit (JDK) adalah class `InputStreamReader` yang terdapat pada package `java.io`.

Class ini berfungsi sebagai penghubung antara aliran data byte (`InputStream`) dengan aliran data karakter (`Reader`).

## 2. Cara Kerja

- `InputStream` digunakan untuk membaca data dalam bentuk byte.
- `Reader` digunakan untuk membaca data dalam bentuk karakter.
- `InputStreamReader` mengubah byte menjadi karakter berdasarkan charset yang digunakan.

Dengan demikian, program dapat membaca data karakter dari sumber yang sebelumnya menyediakan data dalam bentuk byte.

## 3. Contoh Kode Java

```java
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.IOException;

public class ContohInputStreamReader {

    public static void main(String[] args) {

        try (
            FileInputStream input =
                new FileInputStream("data.txt");

            InputStreamReader adapter =
                new InputStreamReader(
                    input, StandardCharsets.UTF_8);

            BufferedReader reader =
                new BufferedReader(adapter)
        ) {
            String baris;

            while ((baris = reader.readLine()) != null) {
                System.out.println(baris);
            }

        } catch (IOException e) {
            System.out.println("Gagal membaca file.");
        }
    }
}
```

## 4. Hubungan dengan Adapter Pattern

`InputStreamReader` bertindak sebagai Adapter karena menyesuaikan sumber data `InputStream` agar dapat digunakan melalui antarmuka `Reader`.

Class tersebut memungkinkan program menggunakan sumber data byte tanpa harus mengubah sumber data aslinya.

## 5. Hubungan dengan Proyek Layanan KRS Online UNAMIN

Konsep tersebut memiliki kesamaan dengan Adapter yang diterapkan pada proyek Layanan KRS Online UNAMIN.

Pada proyek ini, setiap layanan bank memiliki cara kerja dan format data yang berbeda. Adapter seperti `BankBNIAdapter`, `BankBRIAdapter`, `BankMandiriAdapter`, dan `BankDanamonAdapter` menyesuaikan layanan tersebut agar dapat digunakan melalui antarmuka `PembayaranTarget`.

Perbedaannya adalah `InputStreamReader` menyesuaikan antarmuka pembacaan data, sedangkan Adapter dalam proyek KRS menyesuaikan antarmuka layanan pembayaran dan notifikasi.

## 6. Kesimpulan

`InputStreamReader` merupakan contoh nyata konsep Adapter dalam JDK. Class tersebut membantu menghubungkan dua antarmuka yang berbeda sehingga dapat bekerja bersama tanpa mengubah sumber data aslinya.

Penerapan konsep yang sama dalam proyek Layanan KRS Online UNAMIN membuat berbagai layanan pembayaran dan notifikasi dapat digunakan melalui antarmuka yang seragam.

## 7. Referensi

Oracle. Java SE 21 API Documentation. *Class InputStreamReader*.

https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/io/InputStreamReader.html
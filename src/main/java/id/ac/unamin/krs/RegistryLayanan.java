
package id.ac.unamin.krs;

import java.util.HashMap;
import java.util.Map;

public class RegistryLayanan {

    private final Map<String, PembayaranTarget> daftarBank =
            new HashMap<>();

    private final Map<String, NotifikasiTarget> daftarNotifikasi =
            new HashMap<>();

    // Mendaftarkan layanan pembayaran
    public void daftarkanBank(String nama, PembayaranTarget adapter) {
        if (nama == null || nama.isBlank() || adapter == null) {
            throw new IllegalArgumentException(
                    "Data bank tidak valid");
        }

        daftarBank.put(nama.toLowerCase(), adapter);
    }

    // Mengambil layanan pembayaran
    public PembayaranTarget ambilBank(String nama) {
        PembayaranTarget bank =
                daftarBank.get(nama.toLowerCase());

        if (bank == null) {
            throw new IllegalArgumentException(
                    "Bank tidak terdaftar: " + nama);
        }

        return bank;
    }

    // Mendaftarkan layanan notifikasi
    public void daftarkanNotifikasi(
            String nama, NotifikasiTarget adapter) {

        if (nama == null || nama.isBlank() || adapter == null) {
            throw new IllegalArgumentException(
                    "Data notifikasi tidak valid");
        }

        daftarNotifikasi.put(nama.toLowerCase(), adapter);
    }

    // Mengambil layanan notifikasi
    public NotifikasiTarget ambilNotifikasi(String nama) {
        NotifikasiTarget kanal =
                daftarNotifikasi.get(nama.toLowerCase());

        if (kanal == null) {
            throw new IllegalArgumentException(
                    "Kanal tidak terdaftar: " + nama);
        }

        return kanal;
    }
}

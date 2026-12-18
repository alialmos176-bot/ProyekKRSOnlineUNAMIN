
package id.ac.unamin.krs;

import java.util.HashMap;
import java.util.Map;

public class CekKuotaKelas {

    private final Map<String, Integer> kapasitasTersedia =
            new HashMap<>();

    public CekKuotaKelas() {
        kapasitasTersedia.put("IF301", 2);
        kapasitasTersedia.put("IF302", 1);
        kapasitasTersedia.put("IF303", 0);
    }

    public synchronized void pesan(MataKuliah mataKuliah) {

        String kode = mataKuliah.kode();

        int sisa = kapasitasTersedia.getOrDefault(
                kode, mataKuliah.kapasitas());

        if (sisa <= 0) {
            throw new IllegalStateException(
                    "Kuota kelas penuh: " + mataKuliah.nama());
        }

        kapasitasTersedia.put(kode, sisa - 1);

        System.out.println(
                "Kuota berhasil dipesan untuk " + mataKuliah.kode());
    }

    public synchronized void kembalikan(MataKuliah mataKuliah) {

        String kode = mataKuliah.kode();

        int sisa = kapasitasTersedia.getOrDefault(
                kode, mataKuliah.kapasitas());

        kapasitasTersedia.put(kode, sisa + 1);

        System.out.println(
                "Kuota dikembalikan untuk " + mataKuliah.kode());
    }

    public int sisaKuota(String kode) {
        return kapasitasTersedia.getOrDefault(kode, 0);
    }
}

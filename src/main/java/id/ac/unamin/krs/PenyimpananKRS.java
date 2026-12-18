
package id.ac.unamin.krs;

import java.util.HashMap;
import java.util.Map;

public class PenyimpananKRS {

    private final Map<String, KRS> dataKRS = new HashMap<>();

    public void simpan(KRS krs) {

        if (krs == null || krs.nomorKRS() == null
                || krs.nomorKRS().isBlank()) {
            throw new IllegalArgumentException(
                    "Data KRS tidak valid");
        }

        dataKRS.put(krs.nomorKRS(), krs);

        System.out.println("Data KRS berhasil disimpan.");
    }

    public void hapus(String nomorKRS) {
        dataKRS.remove(nomorKRS);
        System.out.println("Data KRS dibatalkan dari penyimpanan.");
    }

    public KRS cari(String nomorKRS) {
        return dataKRS.get(nomorKRS);
    }

    public int jumlahKRS() {
        return dataKRS.size();
    }
}

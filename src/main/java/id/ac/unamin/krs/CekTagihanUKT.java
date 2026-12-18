
package id.ac.unamin.krs;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

public class CekTagihanUKT {

    private final Set<String> mahasiswaLunas = new HashSet<>();

    public CekTagihanUKT() {
        mahasiswaLunas.add("2026001");
        mahasiswaLunas.add("2026002");
        mahasiswaLunas.add("2026003");
    }

    public TagihanUKT periksa(Mahasiswa mahasiswa) {

        if (mahasiswa == null) {
            throw new IllegalArgumentException(
                    "Data mahasiswa tidak tersedia");
        }

        if (!mahasiswaLunas.contains(mahasiswa.nim())) {
            throw new IllegalStateException(
                    "Mahasiswa belum melunasi UKT");
        }

        return new TagihanUKT(
                mahasiswa.nim(),
                new BigDecimal("3500000"),
                "8800123456789001"
        );
    }
}

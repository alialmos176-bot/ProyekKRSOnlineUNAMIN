
package id.ac.unamin.krs;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class CekPrasyarat {

    private final Map<String, Set<String>> prasyarat =
            new HashMap<>();

    private final Map<String, Set<String>> nilaiLulus =
            new HashMap<>();

    public CekPrasyarat() {

        prasyarat.put("IF301", Set.of("IF201"));
        prasyarat.put("IF302", Set.of("IF202"));

        nilaiLulus.put("2026001",
                new HashSet<>(Set.of("IF201", "IF202")));

        nilaiLulus.put("2026002",
                new HashSet<>(Set.of("IF201")));

        nilaiLulus.put("2026003",
                new HashSet<>(Set.of("IF202")));
    }

    public void periksa(
            Mahasiswa mahasiswa,
            MataKuliah mataKuliah) {

        Set<String> syarat = prasyarat.getOrDefault(
                mataKuliah.kode(), Set.of());

        Set<String> sudahLulus = nilaiLulus.getOrDefault(
                mahasiswa.nim(), Set.of());

        if (!sudahLulus.containsAll(syarat)) {
            throw new IllegalStateException(
                    "Prasyarat mata kuliah belum terpenuhi: "
                    + mataKuliah.nama());
        }
    }
}

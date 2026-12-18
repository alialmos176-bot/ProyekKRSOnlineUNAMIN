
package id.ac.unamin.krs;

import java.time.LocalDateTime;
import java.util.List;

public record KRS(
        String nomorKRS,
        Mahasiswa mahasiswa,
        List<MataKuliah> mataKuliah,
        LocalDateTime tanggalPengisian
) {}

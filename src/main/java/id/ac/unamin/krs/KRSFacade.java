
package id.ac.unamin.krs;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class KRSFacade {

    private final CekTagihanUKT cekUKT;
    private final CekPrasyarat cekPrasyarat;
    private final CekKuotaKelas cekKuota;
    private final PenyimpananKRS penyimpanan;
    private final RegistryLayanan registry;

    public KRSFacade(
            CekTagihanUKT cekUKT,
            CekPrasyarat cekPrasyarat,
            CekKuotaKelas cekKuota,
            PenyimpananKRS penyimpanan,
            RegistryLayanan registry) {

        this.cekUKT = cekUKT;
        this.cekPrasyarat = cekPrasyarat;
        this.cekKuota = cekKuota;
        this.penyimpanan = penyimpanan;
        this.registry = registry;
    }

    public HasilKRS isiKRS(
            Mahasiswa mahasiswa,
            List<MataKuliah> mataKuliah,
            String namaBank,
            String namaKanal,
            String tujuanNotifikasi) {

        List<MataKuliah> kuotaDipesan = new ArrayList<>();
        String nomorKRS = UUID.randomUUID().toString();

        HasilPembayaran pembayaran = null;
        boolean krsTersimpan = false;

        try {
            // 1. Periksa data mahasiswa dan tagihan UKT
            TagihanUKT tagihan = cekUKT.periksa(mahasiswa);

            // 2. Periksa prasyarat seluruh mata kuliah
            if (mataKuliah == null || mataKuliah.isEmpty()) {
                throw new IllegalArgumentException(
                        "Pilih minimal satu mata kuliah");
            }

            for (MataKuliah mk : mataKuliah) {
                cekPrasyarat.periksa(mahasiswa, mk);
            }

            // 3. Pesan kuota kelas
            for (MataKuliah mk : mataKuliah) {
                cekKuota.pesan(mk);
                kuotaDipesan.add(mk);
            }

            // 4. Proses pembayaran melalui Adapter terdaftar
            PembayaranTarget bank = registry.ambilBank(namaBank);

            pembayaran = bank.bayar(tagihan);

            if (pembayaran == null || !pembayaran.berhasil()) {
                throw new IllegalStateException(
                        "Pembayaran UKT gagal");
            }

            // 5. Simpan data KRS
            KRS krs = new KRS(
                    nomorKRS,
                    mahasiswa,
                    List.copyOf(mataKuliah),
                    LocalDateTime.now()
            );

            penyimpanan.simpan(krs);
            krsTersimpan = true;

            // 6. Kirim notifikasi setelah KRS berhasil disimpan
            try {
                NotifikasiTarget kanal =
                        registry.ambilNotifikasi(namaKanal);

                kanal.kirim(
                        tujuanNotifikasi,
                        "Pengisian KRS berhasil. Nomor KRS: "
                                + nomorKRS
                );

            } catch (RuntimeException e) {
                System.out.println(
                        "Peringatan: notifikasi gagal dikirim.");
            }

            return new HasilKRS(
                    true,
                    "Pengisian KRS berhasil",
                    nomorKRS
            );

        } catch (RuntimeException e) {

            // ROLLBACK: hapus KRS jika sudah tersimpan
            if (krsTersimpan) {
                penyimpanan.hapus(nomorKRS);
            }

            // ROLLBACK: batalkan pembayaran jika berhasil
            if (pembayaran != null && pembayaran.berhasil()) {
                try {
                    PembayaranTarget bank =
                            registry.ambilBank(namaBank);

                    bank.batalkan(pembayaran.kodeTransaksi());

                } catch (RuntimeException rollbackError) {
                    System.out.println(
                            "Peringatan: pembatalan pembayaran gagal.");
                }
            }

            // ROLLBACK: kembalikan seluruh kuota yang dipesan
            for (int i = kuotaDipesan.size() - 1; i >= 0; i--) {
                cekKuota.kembalikan(kuotaDipesan.get(i));
            }

            return new HasilKRS(
                    false,
                    "Pengisian KRS gagal: " + e.getMessage(),
                    ""
            );
        }
    }
}

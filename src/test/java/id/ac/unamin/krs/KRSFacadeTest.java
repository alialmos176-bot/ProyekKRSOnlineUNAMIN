
package id.ac.unamin.krs;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class KRSFacadeTest {

    private final Mahasiswa mahasiswa = new Mahasiswa(
            "2026001",
            "Ahmad",
            "ahmad@example.com",
            "081234567890"
    );

    private final MataKuliah mk = new MataKuliah(
            "IF301",
            "Pemrograman Berorientasi Objek",
            3,
            2
    );

    private PembayaranTarget bankSukses() {
        return new PembayaranTarget() {
            @Override
            public HasilPembayaran bayar(TagihanUKT tagihan) {
                return new HasilPembayaran(
                        true, "TEST-001", "Pembayaran berhasil");
            }

            @Override
            public boolean batalkan(String kodeTransaksi) {
                return true;
            }

            @Override
            public String namaBank() {
                return "BANK TEST";
            }
        };
    }

    private NotifikasiTarget notifikasiTest() {
        return new NotifikasiTarget() {
            @Override
            public void kirim(String tujuan, String pesan) {
                // Simulasi pengiriman notifikasi
            }

            @Override
            public String namaKanal() {
                return "TEST";
            }
        };
    }

    private KRSFacade buatFacade(
            PembayaranTarget bank,
            CekKuotaKelas kuota,
            PenyimpananKRS penyimpanan) {

        RegistryLayanan registry = new RegistryLayanan();

        registry.daftarkanBank("TEST", bank);
        registry.daftarkanNotifikasi(
                "TEST", notifikasiTest());

        return new KRSFacade(
                new CekTagihanUKT(),
                new CekPrasyarat(),
                kuota,
                penyimpanan,
                registry
        );
    }

    @Test
    void testPengisianKRSSukses() {

        CekKuotaKelas kuota = new CekKuotaKelas();
        PenyimpananKRS penyimpanan = new PenyimpananKRS();

        KRSFacade facade = buatFacade(
                bankSukses(), kuota, penyimpanan);

        HasilKRS hasil = facade.isiKRS(
                mahasiswa,
                List.of(mk),
                "TEST",
                "TEST",
                "tujuan-test"
        );

        assertTrue(hasil.berhasil());
        assertEquals(1, penyimpanan.jumlahKRS());
        assertEquals(1, kuota.sisaKuota("IF301"));
    }

    @Test
    void testPembayaranGagalDanKuotaDikembalikan() {

        CekKuotaKelas kuota = new CekKuotaKelas();
        PenyimpananKRS penyimpanan = new PenyimpananKRS();

        PembayaranTarget bankGagal = new PembayaranTarget() {
            @Override
            public HasilPembayaran bayar(TagihanUKT tagihan) {
                return new HasilPembayaran(
                        false, "", "Pembayaran ditolak");
            }

            @Override
            public boolean batalkan(String kodeTransaksi) {
                return false;
            }

            @Override
            public String namaBank() {
                return "BANK GAGAL";
            }
        };

        KRSFacade facade = buatFacade(
                bankGagal, kuota, penyimpanan);

        HasilKRS hasil = facade.isiKRS(
                mahasiswa,
                List.of(mk),
                "TEST",
                "TEST",
                "tujuan-test"
        );

        assertFalse(hasil.berhasil());
        assertEquals(0, penyimpanan.jumlahKRS());
        assertEquals(2, kuota.sisaKuota("IF301"));
    }

    @Test
    void testKuotaKelasPenuh() {

        CekKuotaKelas kuota = new CekKuotaKelas();
        PenyimpananKRS penyimpanan = new PenyimpananKRS();

        MataKuliah kelasPenuh = new MataKuliah(
                "IF303", "Kelas Penuh", 3, 0);

        KRSFacade facade = buatFacade(
                bankSukses(), kuota, penyimpanan);

        HasilKRS hasil = facade.isiKRS(
                mahasiswa,
                List.of(kelasPenuh),
                "TEST",
                "TEST",
                "tujuan-test"
        );

        assertFalse(hasil.berhasil());
        assertEquals(0, penyimpanan.jumlahKRS());
        assertEquals(0, kuota.sisaKuota("IF303"));
    }

    @Test
    void testMahasiswaBelumMelunasiUKT() {

        CekKuotaKelas kuota = new CekKuotaKelas();
        PenyimpananKRS penyimpanan = new PenyimpananKRS();

        Mahasiswa belumLunas = new Mahasiswa(
                "9999999",
                "Mahasiswa Belum Lunas",
                "test@example.com",
                "081234567890"
        );

        KRSFacade facade = buatFacade(
                bankSukses(), kuota, penyimpanan);

        HasilKRS hasil = facade.isiKRS(
                belumLunas,
                List.of(mk),
                "TEST",
                "TEST",
                "tujuan-test"
        );

        assertFalse(hasil.berhasil());
        assertEquals(0, penyimpanan.jumlahKRS());
    }

    @Test
    void testBankBRIAdapter() {

        BankBRIAdapter adapter =
                new BankBRIAdapter(new BankBRILegacy());

        TagihanUKT tagihan = new TagihanUKT(
                "2026001",
                new BigDecimal("3500000"),
                "8800123456789001"
        );

        HasilPembayaran hasil = adapter.bayar(tagihan);

        assertTrue(hasil.berhasil());
        assertEquals("BRI", adapter.namaBank());
        assertFalse(hasil.kodeTransaksi().isBlank());
    }
}

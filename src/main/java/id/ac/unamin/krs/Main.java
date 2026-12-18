
package id.ac.unamin.krs;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("       SISTEM KRS ONLINE UNAMIN");
        System.out.println("========================================");

        // 1. Membuat Registry layanan
        RegistryLayanan registry = new RegistryLayanan();

        // 2. Mendaftarkan Adapter pembayaran
        registry.daftarkanBank(
                "BNI",
                new BankBNIAdapter(new BankBNILegacy())
        );

        registry.daftarkanBank(
                "BRI",
                new BankBRIAdapter(new BankBRILegacy())
        );

        registry.daftarkanBank(
                "MANDIRI",
                new BankMandiriAdapter(new BankMandiriLegacy())
        );

        // Adapter baru: Danamon
        registry.daftarkanBank(
                "DANAMON",
                new BankDanamonAdapter(new BankDanamonLegacy())
        );

        // 3. Mendaftarkan Adapter notifikasi
        registry.daftarkanNotifikasi(
                "WHATSAPP",
                new WhatsAppAdapter(new GatewayWhatsApp())
        );

        registry.daftarkanNotifikasi(
                "SMS",
                new SMSAdapter(new GatewaySMS())
        );

        registry.daftarkanNotifikasi(
                "EMAIL",
                new EmailAdapter(new GatewayEmail())
        );

        // 4. Membuat seluruh subsistem
        CekTagihanUKT cekUKT = new CekTagihanUKT();
        CekPrasyarat cekPrasyarat = new CekPrasyarat();
        CekKuotaKelas cekKuota = new CekKuotaKelas();
        PenyimpananKRS penyimpanan = new PenyimpananKRS();

        // 5. Membuat Facade
        KRSFacade facade = new KRSFacade(
                cekUKT,
                cekPrasyarat,
                cekKuota,
                penyimpanan,
                registry
        );

        // 6. Data simulasi mahasiswa
        Mahasiswa mahasiswa = new Mahasiswa(
                "2026001",
                "Ahmad",
                "ahmad@example.com",
                "081234567890"
        );

        MataKuliah mk1 = new MataKuliah(
                "IF301",
                "Pemrograman Berorientasi Objek",
                3,
                2
        );

        MataKuliah mk2 = new MataKuliah(
                "IF302",
                "Basis Data",
                3,
                2
        );

        // 7. Menjalankan proses pengisian KRS
        System.out.println("\n--- PROSES PENGISIAN KRS ---");

        HasilKRS hasil = facade.isiKRS(
                mahasiswa,
                List.of(mk1, mk2),
                "DANAMON",
                "WHATSAPP",
                mahasiswa.nomorTelepon()
        );

        // 8. Menampilkan hasil
        System.out.println("\n--- HASIL PROSES ---");

        if (hasil.berhasil()) {
            System.out.println("Status: BERHASIL");
            System.out.println("Nomor KRS: " + hasil.nomorKRS());
        } else {
            System.out.println("Status: GAGAL");
            System.out.println("Pesan: " + hasil.pesan());
        }

        System.out.println("Jumlah KRS tersimpan: "
                + penyimpanan.jumlahKRS());

        System.out.println("Sisa kuota IF301: "
                + cekKuota.sisaKuota("IF301"));

        System.out.println("Sisa kuota IF302: "
                + cekKuota.sisaKuota("IF302"));

        System.out.println("\n========================================");
        System.out.println("       SIMULASI SELESAI");
        System.out.println("========================================");
    }
}

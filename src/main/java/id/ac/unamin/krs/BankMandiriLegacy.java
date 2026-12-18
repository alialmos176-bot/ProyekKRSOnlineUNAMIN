
package id.ac.unamin.krs;

public class BankMandiriLegacy {

    public int pay(
            String nim,
            String nomorVA,
            long jumlahDalamSen) {

        if (nim == null || nim.isBlank()
                || nomorVA == null || nomorVA.isBlank()
                || jumlahDalamSen <= 0) {
            return 0;
        }

        String nimMask = samarkan(nim);

        System.out.println(
                "Mandiri menerima pembayaran mahasiswa "
                        + nimMask
        );

        return 1; // 1 berarti berhasil
    }

    private String samarkan(String nomor) {
        if (nomor.length() <= 3) {
            return "***";
        }

        return "*".repeat(nomor.length() - 3)
                + nomor.substring(nomor.length() - 3);
    }

    public boolean cancel(String nomorReferensi) {
        return nomorReferensi != null
                && nomorReferensi.startsWith("MANDIRI-");
    }
}

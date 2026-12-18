
package id.ac.unamin.krs;

public class BankBNILegacy {

    public String bayarVA(String nomorVA, long jumlahRupiah) {
        if (nomorVA == null || nomorVA.isBlank()
                || jumlahRupiah <= 0) {
            return "14"; // Data tidak valid
        }

        String nomorVAMask = samarkan(nomorVA);

        System.out.println(
                "BNI memproses pembayaran VA " + nomorVAMask
        );

        return "00"; // Berhasil
    }

    private String samarkan(String nomor) {
        if (nomor.length() <= 4) {
            return "****";
        }

        return "*".repeat(nomor.length() - 4)
                + nomor.substring(nomor.length() - 4);
    }

    public String reversal(String kodeTransaksi) {
        if (kodeTransaksi == null || kodeTransaksi.isBlank()) {
            return "99";
        }

        return "00";
    }
}

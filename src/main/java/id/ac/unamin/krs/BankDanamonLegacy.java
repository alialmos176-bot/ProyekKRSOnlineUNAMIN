
package id.ac.unamin.krs;

public class BankDanamonLegacy {

    public int transfer(String nomorVA, long nominalRupiah) {

        if (nomorVA == null || nomorVA.isBlank()
                || nominalRupiah <= 0) {
            return 0;
        }

        System.out.println("Danamon memproses pembayaran VA.");

        return 1;
    }

    public boolean reversal(String referensi) {
        return referensi != null
                && referensi.startsWith("DANAMON-");
    }
}

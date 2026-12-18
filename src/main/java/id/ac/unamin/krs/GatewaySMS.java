
package id.ac.unamin.krs;

public class GatewaySMS {

    public String kirimSMS(String nomorTujuan, String teks) {
        if (nomorTujuan == null || nomorTujuan.isBlank()
                || teks == null || teks.isBlank()) {
            return "FAILED";
        }

        System.out.println("SMS berhasil dikirim.");
        return "200";
    }
}


package id.ac.unamin.krs;

import java.util.HashMap;
import java.util.Map;

public class BankBRILegacy {

    public Map<String, String> prosesPembayaran(
            Map<String, String> data) {

        Map<String, String> hasil = new HashMap<>();

        String nomorVA = data.get("virtual_account");
        String nominal = data.get("amount");

        if (nomorVA == null || nominal == null) {
            hasil.put("status", "FAILED");
            hasil.put("reference", "");
            hasil.put("message", "Data pembayaran tidak lengkap");
            return hasil;
        }

        try {
            if (new java.math.BigDecimal(nominal).signum() <= 0) {
                hasil.put("status", "FAILED");
                hasil.put("reference", "");
                hasil.put("message", "Nominal tidak valid");
                return hasil;
            }
        } catch (NumberFormatException e) {
            hasil.put("status", "FAILED");
            hasil.put("reference", "");
            hasil.put("message", "Format nominal salah");
            return hasil;
        }

        hasil.put("status", "SUCCESS");
        hasil.put("reference", "BRI-TRX-001");
        hasil.put("message", "Pembayaran diterima");

        return hasil;
    }

    public boolean batalkanPembayaran(String reference) {
        return reference != null
                && reference.startsWith("BRI-TRX-");
    }
}

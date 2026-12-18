
package id.ac.unamin.krs;

import java.util.HashMap;
import java.util.Map;

public class BankBRIAdapter implements PembayaranTarget {

    private final BankBRILegacy bank;

    public BankBRIAdapter(BankBRILegacy bank) {
        this.bank = bank;
    }

    @Override
    public HasilPembayaran bayar(TagihanUKT tagihan) {
        Map<String, String> data = new HashMap<>();

        data.put("virtual_account", tagihan.nomorVirtualAccount());
        data.put("amount", tagihan.jumlah().toPlainString());

        Map<String, String> hasil = bank.prosesPembayaran(data);

        boolean berhasil = "SUCCESS".equals(hasil.get("status"));

        return new HasilPembayaran(
                berhasil,
                hasil.getOrDefault("reference", ""),
                hasil.getOrDefault("message", "Pembayaran gagal")
        );
    }

    @Override
    public boolean batalkan(String kodeTransaksi) {
        return bank.batalkanPembayaran(kodeTransaksi);
    }

    @Override
    public String namaBank() {
        return "BRI";
    }
}

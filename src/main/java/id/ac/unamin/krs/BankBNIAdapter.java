
package id.ac.unamin.krs;

public class BankBNIAdapter implements PembayaranTarget {

    private final BankBNILegacy bank;

    public BankBNIAdapter(BankBNILegacy bank) {
        this.bank = bank;
    }

    @Override
    public HasilPembayaran bayar(TagihanUKT tagihan) {
        String hasil = bank.bayarVA(
                tagihan.nomorVirtualAccount(),
                tagihan.jumlah().longValue()
        );

        if ("00".equals(hasil)) {
            return new HasilPembayaran(
                    true, "BNI-TRX-001", "Pembayaran berhasil"
            );
        }

        return new HasilPembayaran(
                false, "", "Pembayaran ditolak oleh BNI"
        );
    }

    @Override
    public boolean batalkan(String kodeTransaksi) {
        return "00".equals(bank.reversal(kodeTransaksi));
    }

    @Override
    public String namaBank() {
        return "BNI";
    }
}

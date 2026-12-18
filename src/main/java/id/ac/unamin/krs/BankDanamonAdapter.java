
package id.ac.unamin.krs;

public class BankDanamonAdapter implements PembayaranTarget {

    private final BankDanamonLegacy bank;

    public BankDanamonAdapter(BankDanamonLegacy bank) {
        this.bank = bank;
    }

    @Override
    public HasilPembayaran bayar(TagihanUKT tagihan) {

        int hasil = bank.transfer(
                tagihan.nomorVirtualAccount(),
                tagihan.jumlah().longValue()
        );

        if (hasil == 1) {
            return new HasilPembayaran(
                    true,
                    "DANAMON-TRX-001",
                    "Pembayaran Danamon berhasil"
            );
        }

        return new HasilPembayaran(
                false,
                "",
                "Pembayaran Danamon gagal"
        );
    }

    @Override
    public boolean batalkan(String kodeTransaksi) {
        return bank.reversal(kodeTransaksi);
    }

    @Override
    public String namaBank() {
        return "Danamon";
    }
}

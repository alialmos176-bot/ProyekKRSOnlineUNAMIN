
package id.ac.unamin.krs;

public class BankMandiriAdapter implements PembayaranTarget {

    private final BankMandiriLegacy bank;

    public BankMandiriAdapter(BankMandiriLegacy bank) {
        this.bank = bank;
    }

    @Override
    public HasilPembayaran bayar(TagihanUKT tagihan) {

        long jumlahSen = tagihan.jumlah()
                .movePointRight(2)
                .longValueExact();

        int hasil = bank.pay(
                tagihan.nim(),
                tagihan.nomorVirtualAccount(),
                jumlahSen
        );

        boolean berhasil = hasil == 1;

        return new HasilPembayaran(
                berhasil,
                berhasil ? "MANDIRI-TRX-001" : "",
                berhasil ? "Pembayaran berhasil" : "Pembayaran gagal"
        );
    }

    @Override
    public boolean batalkan(String kodeTransaksi) {
        return bank.cancel(kodeTransaksi);
    }

    @Override
    public String namaBank() {
        return "Mandiri";
    }
}

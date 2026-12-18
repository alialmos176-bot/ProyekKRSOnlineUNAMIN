
package id.ac.unamin.krs;

public interface PembayaranTarget {

    HasilPembayaran bayar(TagihanUKT tagihan);

    boolean batalkan(String kodeTransaksi);

    String namaBank();
}

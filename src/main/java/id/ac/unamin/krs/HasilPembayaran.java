
package id.ac.unamin.krs;

public record HasilPembayaran(
    boolean berhasil,
    String kodeTransaksi,
    String pesan
) {
}

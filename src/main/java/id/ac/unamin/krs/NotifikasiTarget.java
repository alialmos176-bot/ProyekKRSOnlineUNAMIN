
package id.ac.unamin.krs;

public interface NotifikasiTarget {

    void kirim(String tujuan, String pesan);

    String namaKanal();
}

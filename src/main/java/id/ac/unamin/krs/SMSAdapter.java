
package id.ac.unamin.krs;

public class SMSAdapter implements NotifikasiTarget {

    private final GatewaySMS gateway;

    public SMSAdapter(GatewaySMS gateway) {
        this.gateway = gateway;
    }

    @Override
    public void kirim(String tujuan, String pesan) {
        String hasil = gateway.kirimSMS(tujuan, pesan);

        if (!"200".equals(hasil)) {
            throw new IllegalStateException(
                    "Notifikasi SMS gagal dikirim");
        }
    }

    @Override
    public String namaKanal() {
        return "SMS";
    }
}

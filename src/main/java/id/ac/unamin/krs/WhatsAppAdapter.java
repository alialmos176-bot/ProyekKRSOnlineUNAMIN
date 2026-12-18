
package id.ac.unamin.krs;

public class WhatsAppAdapter implements NotifikasiTarget {

    private final GatewayWhatsApp gateway;

    public WhatsAppAdapter(GatewayWhatsApp gateway) {
        this.gateway = gateway;
    }

    @Override
    public void kirim(String tujuan, String pesan) {
        boolean berhasil = gateway.sendMessage(tujuan, pesan);

        if (!berhasil) {
            throw new IllegalStateException(
                    "Notifikasi WhatsApp gagal dikirim");
        }
    }

    @Override
    public String namaKanal() {
        return "WhatsApp";
    }
}

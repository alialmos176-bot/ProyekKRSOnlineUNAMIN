
package id.ac.unamin.krs;

public class EmailAdapter implements NotifikasiTarget {

    private final GatewayEmail gateway;

    public EmailAdapter(GatewayEmail gateway) {
        this.gateway = gateway;
    }

    @Override
    public void kirim(String tujuan, String pesan) {
        gateway.send(
                tujuan,
                "Informasi KRS Online UNAMIN",
                pesan
        );
    }

    @Override
    public String namaKanal() {
        return "Email";
    }
}

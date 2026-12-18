
package id.ac.unamin.krs;

public class GatewayWhatsApp {

    public boolean sendMessage(String nomor, String isiPesan) {
        if (nomor == null || nomor.isBlank()
                || isiPesan == null || isiPesan.isBlank()) {
            return false;
        }

        System.out.println("WhatsApp terkirim ke nomor: "
                + "******" + nomor.substring(Math.max(0, nomor.length() - 3)));

        return true;
    }
}

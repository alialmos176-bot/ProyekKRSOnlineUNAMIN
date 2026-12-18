
package id.ac.unamin.krs;

public class GatewayEmail {

    public void send(String email, String subject, String body) {
        if (email == null || email.isBlank()
                || subject == null || body == null) {
            throw new IllegalArgumentException("Data email tidak lengkap");
        }

        System.out.println("Email terkirim dengan subjek: " + subject);
    }
}

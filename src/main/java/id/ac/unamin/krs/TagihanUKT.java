
package id.ac.unamin.krs;

import java.math.BigDecimal;

public record TagihanUKT(
    String nim,
    BigDecimal jumlah,
    String nomorVirtualAccount
) {
}

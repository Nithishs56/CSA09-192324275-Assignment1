package service;

import model.Patient;
import java.math.*;

@FunctionalInterface
public interface FeePolicy {
    BigDecimal charge(Patient patient, BigDecimal fee);

    FeePolicy STANDARD = (p, fee) -> fee;
    FeePolicy SUBSIDY = (p, fee) -> p.eligible()
        ? fee.multiply(new BigDecimal("0.50")).setScale(2, RoundingMode.HALF_UP)
        : fee;
}

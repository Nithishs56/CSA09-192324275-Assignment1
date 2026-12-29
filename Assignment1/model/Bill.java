package model;

import java.math.BigDecimal;
import java.util.Objects;

public final class Bill {
    private final Patient patient;
    private final BigDecimal amount;
    private boolean paid;

    public Bill(Patient patient, BigDecimal amount) {
        this.patient = Objects.requireNonNull(patient);
        if (amount.signum() < 0) throw new IllegalArgumentException("negative fee");
        this.amount = amount.setScale(2);
    }
    public Patient patient() { return patient; }
    public BigDecimal amount() { return amount; }
    public boolean paid() { return paid; }
    public void pay() { paid = true; }
}

package model;

import java.math.BigDecimal;
import java.util.Objects;

public record Doctor(String id, String specialty, BigDecimal fee) implements Identified {
    public Doctor {
        if (id == null || id.isBlank() || specialty == null || specialty.isBlank())
            throw new IllegalArgumentException("missing doctor details");
        id = id.strip();
        if (Objects.requireNonNull(fee).signum() < 0)
            throw new IllegalArgumentException("negative fee");
        fee = fee.setScale(2);
    }
}

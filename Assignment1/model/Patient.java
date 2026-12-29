package model;

public abstract class Patient implements QueueEligible, Identified {
    private final String id;
    private final int age;
    private final boolean eligible;

    protected Patient(String id, int age, boolean eligible) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("blank ID");
        if (age < 0 || age > 120) throw new IllegalArgumentException("invalid age");
        this.id = id.strip();
        this.age = age;
        this.eligible = eligible;
    }

    public final String id() { return id; }
    public final int age() { return age; }
    public final boolean eligible() { return eligible; }
    public abstract int calculatePriority();

    @Override public final boolean equals(Object other) {
        return other instanceof Patient p && id.equals(p.id);
    }
    @Override public final int hashCode() { return id.hashCode(); }
}

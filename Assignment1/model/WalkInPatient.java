package model;

public final class WalkInPatient extends Patient {
    public WalkInPatient(String id, int age) {
        this(id, age, false);
    }
    public WalkInPatient(String id, int age, boolean eligible) {
        super(id, age, eligible);
    }
    @Override public int calculatePriority() { return age() >= 60 ? 1 : 3; }
}

package service;

import model.*;
import model.Appointment.Mode;
import java.time.*;
import java.util.*;
import java.math.BigDecimal;

public final class Centre {
    private static long sequence;
    private static synchronized long nextToken() {
        sequence = Math.incrementExact(sequence);
        return sequence;
    }
    public record Visit(Patient patient, long token) {}
    private final Doctor doctor;
    private final LocalDateTime[] slots;
    private final Appointment[] bookings;
    private final List<Visit> waiting = new ArrayList<>();
    private final Set<String> ids = new HashSet<>();
    private final List<Bill> bills = new ArrayList<>();
    private final FeePolicy policy;

    public Centre(Doctor doctor, LocalDate day, int count, FeePolicy policy) {
        if (count < 0 || count > 16) throw new IllegalArgumentException("invalid capacity");
        this.doctor = Objects.requireNonNull(doctor);
        this.policy = Objects.requireNonNull(policy);
        slots = new LocalDateTime[count];
        bookings = new Appointment[count];
        for (int i = 0; i < count; i++) slots[i] = day.atTime(9, 0).plusMinutes(30L * i);
    }

    public Visit register(Patient p) {
        if (p instanceof AppointmentPatient) throw new IllegalArgumentException("book first");
        return enqueue(p);
    }
    private Visit enqueue(Patient p) {
        if (ids.contains(p.id())) throw new IllegalArgumentException("duplicate ID");
        Visit visit = new Visit(p, nextToken());
        ids.add(p.id());
        waiting.add(visit);
        return visit;
    }
    public Appointment book(AppointmentPatient p, int index, Mode mode) {
        if (index < 0 || index >= slots.length) throw new IllegalArgumentException("invalid slot");
        if (bookings[index] != null) throw new IllegalArgumentException("slot conflict");
        Appointment a = new Appointment(p, doctor, slots[index], mode);
        enqueue(p);
        bookings[index] = a;
        return a;
    }
    public Optional<Appointment> allocate(AppointmentPatient p, int start) {
        return allocate(p, start, Mode.CLINIC);
    }
    public Optional<Appointment> allocate(AppointmentPatient p, int start, Mode mode) {
        if (start < 0 || start > slots.length) throw new IllegalArgumentException("invalid start");
        for (int i = start; i < slots.length; i++) {
            if (bookings[i] != null) continue;
            return Optional.of(book(p, i, mode));
        }
        return Optional.empty();
    }
    public Optional<Bill> serve() {
        if (waiting.isEmpty()) return Optional.empty();
        Visit next = Collections.min(waiting, Comparator
            .comparingInt((Visit v) -> v.patient().calculatePriority())
            .thenComparingLong(Visit::token));
        Patient p = next.patient();
        Bill bill = new Bill(p, policy.charge(p, doctor.fee()));
        waiting.remove(next);
        bills.add(bill);
        return Optional.of(bill);
    }
    public String summary() {
        BigDecimal total = bills.stream().map(Bill::amount).reduce(BigDecimal.ZERO, BigDecimal::add);
        return "registered=" + ids.size() + " served=" + bills.size()
            + " waiting=" + waiting.size() + " billed=INR " + total;
    }
}

package application;

import java.util.Scanner;
import java.math.BigDecimal;
import java.time.LocalDate;
import model.*;
import model.Appointment.Mode;
import service.*;

public class Q10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Doctor d = new Doctor("D1", "General", new BigDecimal("500.00"));
        LocalDate day = LocalDate.of(2026, 12, 22);
        Centre c = new Centre(d, day, 2, FeePolicy.SUBSIDY);
        while (in.hasNext()) {
            String kind = in.next(), id = in.next();
            int age = in.nextInt();
            boolean eligible = in.nextBoolean();
            try {
                switch (kind) {
                    case "W", "E" -> {
                        Patient p = kind.equals("E") ? new EmergencyPatient(id, age, eligible)
                            : new WalkInPatient(id, age, eligible);
                        System.out.println(id + " token=" + c.register(p).token());
                    }
                    case "C", "T" -> {
                        var p = new AppointmentPatient(id, age, eligible);
                        var a = c.allocate(p, 0, kind.equals("T") ? Mode.TELE : Mode.CLINIC);
                        System.out.println(id + " " + a.map(x -> x.mode() + " " + x.time())
                            .orElse("No slot"));
                    }
                    default -> System.out.println("Invalid category");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println(id + " " + ex.getMessage());
            }
        }
        while (true) {
            var result = c.serve();
            if (result.isEmpty()) break;
            Bill b = result.get();
            System.out.println(b.patient().id() + " INR " + b.amount());
        }
        System.out.println(c.summary());
        System.out.println("Empty queue=" + c.serve().isEmpty());
        Patient test = new WalkInPatient("R", 42, true);
        System.out.println("Standard=" + FeePolicy.STANDARD.charge(test, d.fee()));
        System.out.println("Rounded=" + FeePolicy.SUBSIDY.charge(test, new BigDecimal("99.99")));
    }
}

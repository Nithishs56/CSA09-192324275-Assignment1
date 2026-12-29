package application;

import java.util.Scanner;
import java.math.BigDecimal;
import java.time.LocalDate;
import model.*;
import model.Appointment.Mode;
import service.*;

public class Q03 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Doctor d = new Doctor("D1", "General", new BigDecimal("500.00"));
        LocalDate day = LocalDate.of(2026, 12, 22);
        Centre c = new Centre(d, day, 2, FeePolicy.SUBSIDY);
        for (int i = 1; i <= 3; i++) {
            var a = c.allocate(new AppointmentPatient("A" + i, 35), in.nextInt());
            System.out.println(a.map(x -> x.time().toString()).orElse("No slot"));
        }
        c.register(new EmergencyPatient("E", 40));
        while (true) {
            var next = c.serve();
            if (next.isEmpty()) break;
            System.out.println(next.get().patient().id());
        }
    }
}

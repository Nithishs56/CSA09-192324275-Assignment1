package application;

import java.util.Scanner;
import java.math.BigDecimal;
import java.time.LocalDate;
import model.*;
import model.Appointment.Mode;
import service.*;

public class Q02 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Doctor d = new Doctor("D1", "General", new BigDecimal("500.00"));
        LocalDate day = LocalDate.of(2026, 12, 22);
        Centre c = new Centre(d, day, 2, FeePolicy.SUBSIDY);
        Doctor[] doctors = {d, new Doctor("D2","ENT",new BigDecimal("300"))};
        Appointment[][] slots = new Appointment[doctors.length][];
        Patient[][] waiting = new Patient[doctors.length][];
        for (int i = 0; i < doctors.length; i++) {
            slots[i] = new Appointment[in.nextInt()];
            waiting[i] = new Patient[slots[i].length + 5];
            System.out.println(doctors[i].id() + " slots=" + slots[i].length
                + " queue capacity=" + waiting[i].length);
        }
    }
}

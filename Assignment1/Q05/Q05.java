package application;

import java.util.Scanner;
import java.math.BigDecimal;
import java.time.LocalDate;
import model.*;
import model.Appointment.Mode;
import service.*;

public class Q05 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Doctor d = new Doctor("D1", "General", new BigDecimal("500.00"));
        LocalDate day = LocalDate.of(2026, 12, 22);
        Centre c = new Centre(d, day, 2, FeePolicy.SUBSIDY);
        Centre second = new Centre(d, day.plusDays(1), 2, FeePolicy.STANDARD);
        for (Centre branch : new Centre[]{c, second}) {
            var v = branch.register(new WalkInPatient(in.next(), 30));
            System.out.println(v.patient().id() + " token=" + v.token());
        }
    }
}

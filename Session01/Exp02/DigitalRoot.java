import java.util.Scanner;

public class DigitalRoot {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        while (input.hasNextLine()) {
            String number = input.nextLine().trim();
            if (!number.matches("[0-9]+")) {
                System.out.println("Invalid number");
                continue;
            }
            while (number.length() > 1) {
                long sum = 0;
                for (char digit : number.toCharArray()) {
                    sum += digit - '0';
                }
                number = Long.toString(sum);
            }
            System.out.println(number);
        }
    }
}

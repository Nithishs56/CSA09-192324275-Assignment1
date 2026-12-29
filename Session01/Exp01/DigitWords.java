import java.util.Scanner;
import java.util.StringJoiner;

public class DigitWords {
    public static void main(String[] args) {
        String[] words = {"Zero", "One", "Two", "Three", "Four",
                          "Five", "Six", "Seven", "Eight", "Nine"};
        Scanner input = new Scanner(System.in);
        while (input.hasNextLine()) {
            String number = input.nextLine().trim();
            if (!number.matches("-?[0-9]+")) {
                System.out.println("Invalid number");
                continue;
            }
            StringJoiner result = new StringJoiner(" ");
            for (char c : number.toCharArray()) {
                result.add(c == '-' ? "Minus" : words[c - '0']);
            }
            System.out.println(result);
        }
    }
}

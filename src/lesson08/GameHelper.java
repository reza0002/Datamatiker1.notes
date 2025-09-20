package lesson08;
import java.util.Scanner;

public class GameHelper {
    private Scanner scanner = new Scanner(System.in);

    // Beder brugeren om en position mellem 0 og 6
    public int getUserInput() {
        System.out.print("Gæt en position (0-6): ");
        while (true) {
            if (scanner.hasNextInt()) {
                int input = scanner.nextInt();
                if (input >= 0 && input <= 6) {
                    return input;
                }
            } else {
                scanner.nextInt();
            }
            System.out.print("Ugyldigt input. Prøv igen (0-6): ");
        }
    }

}

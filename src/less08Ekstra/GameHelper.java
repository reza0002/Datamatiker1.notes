package less08Ekstra;
import java.util.Scanner;

public class GameHelper {

    private Scanner scanner = new Scanner (System.in);

    public int getUserInput( String tekst){
        System.out.print(tekst + "  ");
        int input = scanner.nextInt();
        return input;

    }
}
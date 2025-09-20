package lesson05;
import java.util.Scanner;

public class TivoliRideTest { //Test klassen som jeg bruger til at køre programmet
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in); //for at aktivere scanneren, så den kan modtage/give input

        TivoliRide person = new TivoliRide(); //Bruger det som objekt (for at bruge min Classe)

        System.out.println("\nHej, og Velkommen til VR Dragon Karusellen!!!!"); //Printer mine velkomstbeskeder
        System.out.println("Inden vi starter skal du blot svare på nogle sikkerhedsspørgsmål...\n");

        System.out.print("Indtast først dit navn: \n "); // første spørgsmål. og \n indikere at vi ønsker "new line"
        person.name = input.nextLine();

        System.out.print("Indtast din alder: \n");
        person.age = input.nextInt();

        System.out.print("Nu kommer vi faktisk til det vigtigste.. Indtast din højde: \n");
         person.height=  input.nextDouble();

         if (person.isAllowed(person.height)) {
             System.out.print("Perfekt, du godkendt!!!"+ " " + "Velkommen ombord" + " "+ person.name +
                     ", sæt dig til rette og nyd Denne fantastiske forlystense");

         }else {
             System.out.println("Desværre" + " " + person.name + ", du for lav");
             System.out.print("Prøv igen næste år, håber du vokset til den tid");
         }




    }
}

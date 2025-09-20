package lesson05; // Fortæller hvilken mappe classen
import java.util.Scanner; //bruges så man senere kan scanne inputet fra brugeren

public class TivoliRide {
    //Attributter såsom personens navn ,højde, alder og hvad grænsen skal være for at kunne prøve kaussellen.
    public String name;
    public int age;
    public double height;
    public boolean isAllowed (double height){ //En metode der fortæller os, om vedkommende er høj nok til at prøve den
        return height >= 196;
    }

    public void person (double height) {
        this.height = height;
        this.isAllowed(height);
    }
    public void Velkomstbesked(){ //Sætter min ønskede startekst
        System.out.println("Hej og Velkommen til Dragon Karusellen!!!");
        System.out.println("Inden vi starter skal du blot svare på nogle sikkerhedsspørgsmål");
    }
}

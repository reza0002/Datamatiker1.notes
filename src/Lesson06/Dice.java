package Lesson06;

import java.util.Random; //importere javas indbyggede random-scanner/klasse, som er den der spytter de tilfældige givende tal ud


public class Dice { // vi opretter vores Class "Dice", som beskriver hvad vores terning skal gøre
    Random rand = new Random(); // Opretter en random generator, som bruges til at rulle terningen med de tilfældige givende tal

    public int rollDice() { //kalder vores metode for rollDice, som skal give os tallene 1-6
        return rand.nextInt(6) + 1; //ruller terning og gir os tal mellem 1 og 5, derfor lægger den +1 på (så vi får 1-6)
    }
}

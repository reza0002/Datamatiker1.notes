package guessnumber;

import java.util.Random;

// Denne klasse indeholder selve spillets logik.
// Den holder styr på det hemmelige tal, og hvor mange forsøg spilleren har brugt.
    class Game {
        private final int secretNumber;
        private int attempts = 0;

        // Konstruktor: spillet vælger et tilfældigt tal mellem 1 og maxNumber
        public Game(int maxNumber) {
            Random rnd = new Random();
            this.secretNumber = rnd.nextInt(maxNumber) + 1; // hemmeligt tal
        }

        // Tjekker spillerens gæt mod det hemmelige tal
        // Returnerer true hvis gættet er korrekt, ellers false
        public boolean checkGuess(int guess) {
            attempts++;
            if (guess == secretNumber) {
                System.out.println("Korrekt! Du gættede tallet på " + attempts + " forsøg.");
                return true; // Spilleren har gættet rigtigt
            } else if (guess < secretNumber) {
                System.out.println("For lavt!");
            } else {
                System.out.println("For højt!"); // Hvis brugeren skrev noget forkert (fx bogstaver)
            }
            return false;
        }
    }


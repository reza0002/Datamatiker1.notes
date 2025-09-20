package guessnumber;

import java.util.Scanner;

    // Denne klasse repræsenterer en spiller i spillet.
// Spilleren har et navn og kan afgive et get (input fra tastatur).
    class Player {
        private final String name;
        private final Scanner scanner;

        // Konstruktor til at oprette en spiller med navn og scanner
        public Player(String name, Scanner scanner) { // Opret en spiller
            this.name = name;
            this.scanner = scanner;
        }

        // Hent spillerens navn
        public String getName() {
            return name;
        }

        // Spilleren laver et gæt
        // Læs input fra tastatur og konverter til heltal
        public int makeGuess() {
            System.out.print(name + ", skriv dit gæt: ");
            while (true) { // Spillet kører i en løkke indtil spilleren gætter rigtigt
                try {
                    return Integer.parseInt(scanner.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.print("Ugyldigt input. Prøv igen: ");
                }
            }
        }
    }


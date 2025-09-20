package lesson08;

public class battleshipGame {
    private ship ship;
    private GameHelper helper;
    private int shotsFired = 0;

    public battleshipGame() {
        // Skibet placeres tilfældigt mellem 0 og 3 (så det ikke går udenfor 0-6)
        int startPosition = (int) (Math.random() * 4);
        ship = new ship (startPosition);
        helper = new GameHelper();
    }
    public void play() {
        System.out.println("=== Welcome, Captain! ===");
        System.out.println("Enemy ship is hiding on positions 0-6.");
        System.out.println("Sink it by hitting all 3 cells!");

        while (!ship.isSunk()) {
            System.out.print("Enter your ");
            System.out.print("shot (0-6): ");
            int guess = helper.getUserInput();
            shotsFired++;

            if (ship.shootAt(guess)) {
                System.out.println("Hit!");
            } else {
                System.out.println("Miss!");
            }
        }
        System.out.println("Hit! You sank my battleship!");
        System.out.println("Victory! You sank the enemy ship in " + shotsFired + " shots!");
    }



    // Main metode til at starte spillet
    public static void main(String[] args) {
        battleshipGame game = new battleshipGame();
        game.play();
    }

}

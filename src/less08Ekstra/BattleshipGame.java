package less08Ekstra;

public class BattleshipGame {
    //opretter en varibal af de 2 klasser, og bruger private så det kun er denne klasse der kan se og bruge dem
    private Ship ship = new Ship();
    private GameHelper helper = new GameHelper();

    public static void main(String[]args){
        BattleshipGame game = new BattleshipGame();
        game.startGame();

    }
    public void startGame(){
        ship.setPositions(2); //vi sætter skibets position på 2,3,4

        System.out.println("Velkommen til Battleship! Din fjende har nu indtaget deres positioner!");
        System.out.println("Klar til at gætte hvor på havet de er?");
        System.out.println();

        while (!ship.isSunk()){
            int guess = helper.getUserInput("Gæt en poistion 0-6: ");
            String resultat = ship.checkhits(guess);
            System.out.println(resultat);
        }
        System.out.println("Tillykke! Du har sunket skibet! ");
        System.out.println("Spillet er nu slut.");
    }
}

package Lesson06;

public class DiceManTest { // nu skaber vi test class, hvor vi samler infoen fra de 2 andre Classes og tilføjer det sidste
    public static void main(String[] args){
        Dice dice = new Dice(); //skaber vores dice/terning objekt
        DiceMan diceMan = new DiceMan("The Dice Man, "); //opretter DiceMan og gir ham navnet, når vi kører systemet

        while(diceMan.numberOfActivities() < 5){ // laver et loop så længe vores DiceMan har lavet mindre end de 5 aktiviteter
            int roll = dice.rollDice(); //Ruller terningen og gemmer variablen  i "roll"
            System.out.println("the Dice Man rolled: " + roll); //Skriver hvad terning slaget blev
            diceMan.doActivity(roll); //nu bruger vi den "metode" vi lavede i "DiceMan class"
        }

        System.out.println("The Dice Man have Completed 5 activities today"); // vores afsluttende besked, når loopet er færdigt
    }
}

package Lesson06;

public class DiceMan { // holder styr på vores DiceMan
    public String name; //for at navngive Diceman
    public int numberOfActivities; // for at vide hvor mange antal aktiviteter han har lavet

    public DiceMan(String name) { // vores konstruktør
        this.name = name; //for at gemme/sæt navnet vi gir ham
        this.numberOfActivities = 0; //vi sætter startværdien til 0 (= han starter med 0 aktiviteter)
    }

    public void doActivity(int roll) { // metode der viser os hvad han gør ud fra de forskellige slag
        if (roll == 1){
            System.out.println(name + "Eats breakfast.");
        }  else if (roll == 2){
            System.out.println(name + "Studying something boring.");
        } else if (roll == 3){
            System.out.println(name + "Went swimming");
        } else if(roll== 4){
            System.out.println(name + "Went fishing.");
        } else if(roll== 5){
            System.out.println(name + "Call his mom.");
        } else if(roll == 6){
            System.out.println(name + "Went back to bed");
        }
        numberOfActivities++; //tæller en aktivitet mere, altså +1
    }
    public int numberOfActivities(){ // giver os antallet af de aktiviteter vores Diceman har lavet
        return numberOfActivities;
    }
}

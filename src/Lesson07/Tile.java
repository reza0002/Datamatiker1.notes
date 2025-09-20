package Lesson07;

public class Tile {
    private char letter; //variablerne
    private int value;

public Tile(char letter, int value) { //Konstruktør
    this.letter =  letter;
    this.value =  value;
}
public char getLetter(){ //getters
    return letter;
    }
    public int getValue(){
    return value;
    }

    public void setLetter(char letter) { //setters
        this.letter = letter;
    }
    public void setValue(int value){
    this.value= value;
    }

    public static void printTile(Tile tile){ //metoden printTile
    System.out.println("Letters: " + tile.letter + " Value: " + tile.value);

    }

    public String toString() {
    return "Tile (letter=" + letter + ", Value= " + value + ")";
    }

    public boolean equals(Tile obj) {
       if (this.letter == obj.letter ){
           if (this.value == obj.value){
               return true;
           }
       }
       return false;
    }
}

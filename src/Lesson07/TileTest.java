package Lesson07;

public class TileTest {
    public static void main(String[] args){
        Tile t1 = new Tile ('A', 10);
        Tile t2 = new Tile ('S', 8);
        Tile t3 = new Tile ('Z', 2);
        Tile t4 = new Tile ('A', 10);

        Tile.printTile(t1);
        Tile.printTile(t2);
        Tile.printTile(t3);
        Tile.printTile(t4);

        System.out.println("t1 og t4 er ens: " + t1.equals(t4));
        System.out.println("t1 og t4 er ens: " + t1.equals(t3));
    }
}

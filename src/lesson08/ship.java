package lesson08;

public class ship {

    private int[] positions;       // Skibets positioner (3 felter)
    private boolean[] hits;        // Hvilke positioner er blevet ramt

    // Konstruktør: placerer skibet på 3 sammenhængende felter
    public ship(int startPosition) {
        positions = new int[3];
        hits = new boolean[3];

        // Skibet fylder 3 pladser: fx 2,3,4
        positions[0] = startPosition;
        positions[1] = startPosition + 1;
        positions[2] = startPosition + 2;

        // Alle hits starter som false (ikke ramt)
        hits[0] = false;
        hits[1] = false;
        hits[2] = false;
    }

    // Tjekker om et gæt rammer skibet
    public boolean shootAt(int position) {
        for (int i = 0; i < positions.length; i++) {
            if (positions[i] == position) {
                hits[i] = true; // Markér som ramt
                return true;
            }
        }
        return false; // Ramte ikke
    }

    // Tjekker om hele skibet er sunket (alle positioner ramt)
    public boolean isSunk() {
        for (boolean hit : hits) {
            if (!hit) {
                return false; // Ikke alle dele ramt endnu
            }
        }
        return true;
    }
}

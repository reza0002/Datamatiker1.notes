package less08Ekstra;

public class Ship {
    private int[] positions;
    private boolean[] hits;

    //konstruktør / hvor jeg intialisere vores arryas, hvor jeg har givet dem værdien 3
    public Ship() {
        positions = new int[3];
        hits = new boolean[3];
    }

    //først vil vi gemme skibets positioner

    //sætter skibets placering - og bruger 'i' som en form af variabel
    public void setPositions(int start) {
        for (int i = 0; i < 3; i++) {
            positions[i] = start + i;
        }
    }

    //henter skibets placering
    public int[] getPositions() {
        return positions;
    }

    // nu skal vi holde styr på hvilke felter der bliver ramt
    public String checkhits(int skud) {
        for (int i = 0; i < positions.length; i++) {
            if (positions[i] == skud) {
                hits[i] = true;

                if (isSunk()){
                    return "sunk"; // hvis alle felter er ramt
                } else {
                    return "hit!"; //hvis et felt blir ramt
                }
            }

        }
        return "miss"; //hvis ingen felter ramt

    }
    // for at tjekke om skibet blir sunket
    public boolean isSunk() {
        for (int i = 0; i < hits.length; i++){
            if (!hits[i]){
                return false; //hvis ikke alle felter er ramt
            }
        }
        return true; // Alle placeringerne er ramt
    }
}
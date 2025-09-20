package lesson3;

public class rectangle {
    //Attributer såsom længe og bredde
    private double length;
    private double width;

    //konstruktør såsom rectangle (firkant) eller også forstået som Inputs af den data man vil gemme (eller bruge)
    public rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
    //beregn arealet
    public double GetArea() {
        return length * width;
    }
    //beregningen af omkredsen
    public double GetPerimeter() {
        return length + width * 2;
    }
    //viser informationen af rectanglen
    public void ShowInfo() {
        System.out.println("Area is " + GetArea () + " length is " + length  + " width is " + width);
    }

}


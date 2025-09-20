package lesson3;

public class rectangletest {

    public static void main(String[] args) {
        OpretRectangle();
    }
    public static void OpretRectangle(){
        rectangle r1 =new rectangle(5,5);
        UdskrivAreal(r1);
        rectangle r2=new rectangle(10,10);
        UdskrivAreal(r2);

    }

    public static void UdskrivAreal(rectangle r){
        System.out.println("Udskriv Areal " + r.GetArea());
        if (r.GetArea() > 50) {
            System.out.println("firkanten er stor!");
        } else {
                System.out.println("firkanten er lille!");

        }
        System.out.println("Udskriv omkreds " + r.GetPerimeter());
        r.ShowInfo();

    }


}


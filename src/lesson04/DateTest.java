package lesson04;

public class DateTest {
    public static void main(String[] args) {
        //Opretter selve datooplysningerne (hvilken dag det er, måned, år osv)
        String month = "September";
        int day = 1;
        int year = 2025;

        OpretNyDate (month,day,year); //en metode til at oprette og udskrive datoformaten
    }
    public static void OpretNyDate (String month, int day, int year)
    {
        Date d = new Date();

        d.day = day;
        d.year = year;
        d.month = month;
        UdskrivDate (d, true); //udskriver den amerikanske format, da den nedenunder er sat som den der er "true"
        UdskrivDate (d,false); // udskriver den europæriske format, da den er sat som false/falske" i denne omgang

    }
    public static void UdskrivDate (Date d, boolean Amerikansk){
        //udskriver datoen i den valgte format (true/false) i dette tilfælde er amerikansk "true"

        if (Amerikansk){
            System.out.println("Amerikansk format: "+ d.month + " " + d.day + ", " + d.year);
        }else {
            System.out.println("Europærisk format: " + d.day + " " +d.month+ " " + d.year);
        }
    }


}

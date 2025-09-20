package lesson04;

public class DateTest2 {
    public static void main(String[] args) {
        String month = "September";
        int day = 1;
        int year = 2025;

        OpretNyDate(month,day,year);

    }
    public static void   OpretNyDate(String month,int day,int year) {

        Date d = new Date();
        d.month = month;
        d.day = day;
        d.year = year;

        System.out.println("Den Amerikansk format:  " + month + " " + day + ", " + year);
        System.out.println("Den Europærisk format:  " + day + " " + month + " " + year);

    }
}

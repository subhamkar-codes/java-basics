import java.util.Date;
import java.util.Scanner;

public class CWH_V97_DateClass {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Date d = new Date();
        System.out.println(d);
        System.out.println(d.getDate());
        System.out.println(d.getTime());
        System.out.println(d.getYear());
    }
}

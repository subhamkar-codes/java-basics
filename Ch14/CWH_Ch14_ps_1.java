import java.util.Scanner;

public class CWH_Ch14_ps_1 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        int a = 5 --> Syntax error
        int a = 5;
        int b = 6;
//        c = a/b  --> Syntax error

        int age = 19;
        int year_born = 2000 - 19; // Logical Error....

        try {
            System.out.println(6/0);
        } catch (Exception e) {
            System.out.println(e);
        }


    }
}

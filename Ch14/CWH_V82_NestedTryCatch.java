import java.util.Scanner;

public class CWH_V82_NestedTryCatch {
    static void main(String[] args) {
        int [] marks = new int[3];
        marks[0]=7;
        marks[1]= 56;
        marks[2]= 90;
        boolean flag = true;
            Scanner sc = new Scanner(System.in);
        while(flag) {
            System.out.println("Enter the value of the index");
            int ind = sc.nextInt();
            try {
                System.out.println("Welcome to daily life of Subham ");
                try {
                    System.out.println(marks[ind]);
                    flag = false;

                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println("Sorry this does not exist");
                    System.out.println("Exception in Level 2");
                }
            } catch (Exception e) {
                System.out.println("Exception is Level 1");
            }
        }
    }
}

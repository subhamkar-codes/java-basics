import java.util.Scanner;

class maxT extends Exception {
    public maxT(String IGotItAllWrong) {
        super(IGotItAllWrong); // Pass message to Exception so getMessage() works
    }
}

public class CWH_Ch14_ps_3 {
    public static void accessArray() throws maxT {
        boolean flag = true;
        int[] marks = new int[3];
        marks[0] = 7;
        marks[1] = 56;
        marks[2] = 90;
        Scanner sc = new Scanner(System.in);
        int ind;
        int i = 0;

        while (flag && i < 5) {
            try {
                System.out.println("Enter the value of the index ");
                ind = sc.nextInt();
                System.out.println("The value of marks[ind] is " + marks[ind]);
                flag = false;
            } catch (Exception e) {
                System.out.println("Invalid index");
                i++;
            }
        }

        if (i >= 5) {
            throw new maxT("IGotItAllWrong: I failed!");
        }
    }

    public static void main(String[] args) {
        try {
            accessArray();
        } catch (maxT e) {
            System.out.println(e.getMessage());
        }
    }
}
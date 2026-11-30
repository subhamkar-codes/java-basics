import java.util.Scanner;

public class CWH_V81_ExceptionHandel {
    static void main(String[] args) {
         int [] marks = new int[3];
         marks[0]=7;
         marks[1]= 56;
         marks[2]= 90;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the array index: ");
        int ind = sc.nextInt();

        System.out.println("Enter the numbers");
        int number = sc.nextInt();
        try{
            System.out.println("Thge value at array ondex entered is:  "+ marks[ind]);
            System.out.println("The value of array-value/number is: "+ marks[ind]/number);
        }
        catch (ArithmeticException e){
            System.out.println("u can not divide a number by 0");
            System.out.println(e);
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Enter a valid array number");
            System.out.println(e);
        }
        catch (Exception e){
            System.out.println("Some other exception occurred!! ");
            System.out.println(e);
        }
    }
}

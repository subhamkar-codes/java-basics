import java.sql.SQLOutput;
import java.util.Scanner;

class NegativeException  extends Exception{

    public String tostring(){
        return "Radius cannot be Negative";
    }

    public String getMessage(){
        return "Radius cannot be Negative";
    }
}




public class CWH_V84_throw {
    public static double area(int r) throws NegativeException{
        if (r < 0){
            throw new NegativeException();
        }
        double result = Math.PI * r * r;
        return  result;
    }

   public static int divide(int a , int b)throws ArithmeticException {
        int result = a/b;
        return result;
    }




    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      try {
      int c = divide(6,0);
        System.out.println(c);
      } catch (Exception e) {
          System.out.println("U can divide a number by zero");
          System.out.println(e);
      }
      try {
      double ar = area(6);
          System.out.println(ar );
      } catch (NegativeException e) {
          System.out.println("Radius cannot be Negative");
      }




    }
}

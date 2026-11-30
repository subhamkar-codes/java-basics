import java.util.Scanner;
class MyException  extends Exception{
    
    public String tostring(){
        return "I am toString()";
    }

    public String getMessage(){
        return "I am getMessage()";
    }
}


public class CWH_V83_ExceptionClass {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if (a < 99){
            try {
            throw new MyException();
            } catch (MyException e) {
                System.out.println(e.getMessage());
                System.out.println(e.tostring());
                System.out.println(e);
                e.printStackTrace();
                System.out.println("Finished");
            }
        }



    }
}

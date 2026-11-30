import java.util.Scanner;

public class CWH_V85_FinallyBlock {
    public static int greet(){
        try {
            int a = 50;
            int b = 0;
            int c = a/b;
            return c;
        } catch (Exception e) {
            System.out.println(e);
        }
        finally {
            System.out.println("This the end of the Function");

        }
        return -1;
    }

    public static int loop(){
        try {
            for (int i = 1; i < 10; i++) {
                if (i ==5){
                    break;
                }
                else{
                    System.out.println(i);
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }
        finally {
            System.out.println("End of the method Loop");
        }
        return -1;
    }



    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = greet();
        System.out.println(k);

        int l= loop();
        System.out.println(l);
    }
}

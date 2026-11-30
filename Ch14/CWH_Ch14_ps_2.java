public class CWH_Ch14_ps_2 {
    static void main(String[] args) {
        try {
            int a = 6666/0;


        }catch (IllegalArgumentException e){
            System.out.println("hehe");
        }
        catch (ArithmeticException e){
            System.out.println("haha");
        }
    }
}

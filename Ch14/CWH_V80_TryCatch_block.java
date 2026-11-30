public class CWH_V80_TryCatch_block {
    static void main(String[] args) {
        int a = 6000;
        int b = 0;
        try {
        int c = a/b;
         System.out.println("The Result is "+c);

        } catch (Exception e) {
            System.out.println("We failed to divide");
            System.out.println("Reason: " + e);
        }


    }
}

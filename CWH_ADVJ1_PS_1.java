import java.util.ArrayList;

public class CWH_ADVJ1_PS_1 {
    public static void main(String[] args) {
        ArrayList<String> ar = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            ar.add("Student " + (i + 1));
        }

        // Using a for-each loop
        for (Object o : ar) {
            System.out.println(o);
        }
    }
}

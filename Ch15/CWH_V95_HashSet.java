import java.util.HashSet;
import java.util.Scanner;

public class CWH_V95_HashSet {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashSet<Integer> hs = new HashSet<>();
        hs.add(6);
        hs.add(8);
        hs.add(3);
        hs.add(11);
        hs.add(11);
        System.out.println(hs);
    }
}

import java.util.ArrayDeque;
import java.util.Scanner;

public class CWH_V92_ArrayDeque {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayDeque <Integer> ad1 = new ArrayDeque<>();
        ad1.add(6);
        ad1.addLast(9);
        ad1.addFirst(1);
        ad1.add(56);
        System.out.println(ad1.getFirst());
        System.out.println(ad1.getLast());
    }
}

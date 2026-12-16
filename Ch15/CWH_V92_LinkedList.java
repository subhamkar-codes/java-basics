import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;

public class CWH_V92_LinkedList {
    public static void main(String[] args) {
        LinkedList<Integer> l1 = new LinkedList<>();
        LinkedList<Integer> l2 = new LinkedList<>();
        l2.add(11);
        l2.add(12);
        l2.add(13);

        l1.add(6);
        l1.add(7);
        l1.add(4);
        l1.add(6);
        l1.add(5);

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the the number of element u want to add in your LinkedList");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.println("Enter your element");
            int e = sc.nextInt();
            l1.add(i, e);
        }


        l1.addLast(103);
        l1.addFirst(578);

        l1.addAll(l2);

        for (int i = 0; i < l1.size(); i++) {
            System.out.print(l1.get(i)+", ");
        }
    }
}

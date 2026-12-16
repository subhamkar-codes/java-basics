import java.util.*;
public class CWH_V90_ArrayList {
    static void main(String[] args) {
    ArrayList<Integer> l1 = new ArrayList<>();
    ArrayList<Integer> l2 = new ArrayList<>(5);
        l2.add(11);
        l2.add(12);
        l2.add(13);


//        l1.add(6);
//        l1.add(7);
//        l1.add(4);
//        l1.add(6);
//        l1.add(5);
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the the number of element u want to add in your ArrayList");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.println("Enter your element");
            int e = sc.nextInt();
            l1.add(i, e);
        }
        l1.addAll(l2);
        l1.set(8,69);
        System.out.println(l1.indexOf(7));
        System.out.println(l1.contains(7));
//        l1.clear();
        for (int i = 0; i < l1.size(); i++) {
            System.out.print(l1.get(i)+", ");
        }

    }
}

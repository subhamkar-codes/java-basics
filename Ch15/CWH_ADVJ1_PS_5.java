import java.util.HashSet;

public class CWH_ADVJ1_PS_5 {
    static void main(String[] args) {
        HashSet <Integer> hs = new HashSet<>();
        hs.add(1);
        hs.add(2);
        hs.add(3);
        hs.add(4);
        hs.add(1);
        for(Object o : hs){
            System.out.println(o);
        }
    }
}

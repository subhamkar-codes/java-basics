import java.util.ArrayList;

class MyGenerics<T1> {
    int val = 344;
    private T1 t1;

    public MyGenerics(int val, T1 t1) {
        this.val = val;
        this.t1 = t1;
    }

    public int getVal() {
        return val;
    }

    public void setVal(int val) {
        this.val = val;
    }

    public T1 getT1() {
        return t1;
    }

    public void setT1(T1 t1) {
        this.t1 = t1;
    }
}

public class CWH_110_JavaGenerics {
    public static void main(String[] args) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(54);   // index 0
        arrayList.add(643);  // index 1

        int a = arrayList.get(1);
        System.out.println(a);

        MyGenerics<String> g1 = new MyGenerics<>(23, "Subham");
        String name = g1.getT1();
        System.out.println(name);
    }
}

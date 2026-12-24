@Deprecated
class MyDeprecated{
    void meth1(){
        System.out.println("I am deprecated");
    }
}

public class CWH_V112_Ch16_pracSet_Q2andQ3 {
    static void main(String[] args) {
        @SuppressWarnings("deprecation")
        MyDeprecated d1 = new MyDeprecated();
        d1.meth1();
    }
}

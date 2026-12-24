import java.util.Scanner;

@FunctionalInterface
 interface myFunctionalInterface{
    void thisMethod();
//    void thisMethod2();
}

class newPhone extends MyCellPhone{
    @Override
    public void PickCall(){
        System.out.println("Picking up the phone Call");
    }

    @Deprecated
    public int sum(int a, int b){
        return a + b;
    }
}

public class CWH_V108_JavaAnnotations {
    @SuppressWarnings("deprecation")
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        newPhone phone = new newPhone();
        phone.PickCall();
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(phone.sum(a, b));
    }
}

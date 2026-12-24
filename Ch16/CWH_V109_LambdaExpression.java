
@FunctionalInterface
    interface DemoAno{
        void meth1();
//        void meth2();
    }

//class AnonyDemo implements DemoAno {
//    public void display() {
//        System.out.println("Hello");
//    }
//
//    @Override
//    public void meth1() {
//        System.out.println("This is Meth1");
//    }
//
//    @Override
//    public void meth2() {
//        System.out.println("This is Meth2");
//    }
//}
public class CWH_V109_LambdaExpression {
    static void main(String[] args) {
//        AnonyDemo ad = new AnonyDemo();
//        ad.display();
//        ad.meth1();
//        ad.meth2();

        //Anonymous Class
        DemoAno obj = new DemoAno() {
            @Override
            public void meth1() {
                System.out.println("This is Meth1 Lambda");
            }

//            @Override
//            public void meth2() {
//                System.out.println("This is Meth2 Lambda ");
//            }
        };
        obj.meth1();
//        obj.meth2();


        //Lambda Expression

        DemoAno obj2 = ()->{
            System.out.println("I am method 1 from Lambda Expression");
        };
        obj2.meth1();

    }
}

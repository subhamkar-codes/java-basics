interface MyInt{
    void display();
}

public class CWH_V112_Ch16_pracSet_Q4 {
    static void main(String[] args) {
        MyInt i = () -> {
            System.out.println("I am display");
        };
        i.display();
        
    }
}

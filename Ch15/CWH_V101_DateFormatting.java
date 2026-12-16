import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class CWH_V101_DateFormatting {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LocalDateTime dt = LocalDateTime.now();
        System.out.println(dt);

        DateTimeFormatter dft = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String myDate = dt.format(dft);
        System.out.println(myDate);

        DateTimeFormatter dft2 = DateTimeFormatter.ISO_LOCAL_DATE;
        String myDate2 = dt.format(dft2);
        System.out.println(myDate2);

    }
}

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;

public class CWH_ADVJ1_PS_2_3_4 {
    static void main(String[] args) {
        // Question 2
        Date d = new Date();
        System.out.println(d.getHours()+ ":"+d.getMinutes()+ ":"+ d.getSeconds() );

        //Question 3
        Calendar c = Calendar.getInstance();
        System.out.println(c.get(Calendar.HOUR_OF_DAY) +":"+ c.get(Calendar.MINUTE) + ":" + c.get(Calendar.SECOND));

        //Question 4
        LocalDateTime dt = LocalDateTime.now();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("H:m:s");
        String myDate = dtf.format(dt);
        System.out.println(myDate);
    }
}

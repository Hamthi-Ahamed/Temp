import javax.swing.*;
import java.text.SimpleDateFormat;
import java.util.Date;
public class Q7 {
    public static void main(String[] args) {
        Date current= new Date();

        SimpleDateFormat sdf;
        sdf=new SimpleDateFormat("hh:mm:ss a");

        JFrame myWindow =new JFrame();
        myWindow.setSize(800,1000);
        myWindow.setTitle(sdf.format(current));
        myWindow.setVisible(true);

    }
}

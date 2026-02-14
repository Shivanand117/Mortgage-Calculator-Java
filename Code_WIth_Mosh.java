
import java.awt.Point;

public class Code_WIth_Mosh {
    public static void main(String[] args) {
        byte a=20; //primitive datatype
        int b=a;
        a=30;
        System.out.println(b);
        Point point1=new Point(1,1);   //reference datatype
        Point point2=point1;
        point1.x=2;
        System.out.println(point2);
        String msessege ="    Hello World" +"!!  ";
        System.out.println(msessege.endsWith("!!"));
        System.out.println(msessege.startsWith("!!"));
        System.out.println(msessege.length());
        System.out.println(msessege.indexOf("H"));
        System.out.println(msessege.replace("!", "*"));
        System.out.println(msessege.toLowerCase());
        System.out.println(msessege.trim());
        System.out.println(msessege);
        String messegge="Hello \"Mosh\"";
        System.out.println(messegge);
        //c:\Windows\...
        String msg="C:\nwindows\\...";
        System.out.println(msg);
        String mss="C:\\windows\\...";
        System.out.println(mss);
        String msn="C:\twindows\\...";
        System.out.println(msn);



    }
}

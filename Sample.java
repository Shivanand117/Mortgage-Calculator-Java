
import java.util.Scanner;

public class Sample {
    static int d=9;
    public static void main(String[] args) {
        int a=20;
       // int a=10; inside local scope we cant create multiple same variable
        System.out.println(a);
        System.out.println(d);
        System.out.println(Sample.d);
        Scanner sc=new Scanner(System.in);
        sc.nextInt();
       
        
    }
}

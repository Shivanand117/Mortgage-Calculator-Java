
import java.util.Arrays;

public class Arays {
    public static void main(String[] args) {
        // int [] numbers={2,3,6,4,5,7,8};
        // numbers[0]=1;
        // numbers[1]=6;
        // numbers[2]=4;
        // Arrays.sort(numbers);
        // System.out.println(numbers.length);
        // System.out.println(Arrays.toString(numbers));

        //multidimensional arrray
        int [][] a=new int[2][3];
        int [][] b={{1,2,3 },{4,5,6}};
        a [0][0]=1;
        a[0][1]=2;
        a[0][2]=3;
        a[1][0]=4;
        a[1][1]=5;
        a[1][2]=6;
        System.out.println(Arrays.deepToString(a));
        System.out.println(Arrays.deepToString(b));
    

        

    }
}
 
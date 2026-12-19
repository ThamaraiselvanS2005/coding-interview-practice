import java.io.*;
import java.util.*;

public class ReverseTheNumberPreserveSign {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int r = 0;

        if(n<0){
            System.out.print("-");
            n = n * -1;
        }

        while(n != 0)
        {
            r = r * 10 + (n%10);
            n /= 10;
        }
        System.out.print(r);

    }
}

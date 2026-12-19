import java.io.*;
import java.util.*;

public class ManualPowerCalculator {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int b = scan.nextInt();
        int p = 1;

        for(int i = 1 ;i<=b;i++)
        {
            p = p * a;
        }
        System.out.println(p);
    }

}

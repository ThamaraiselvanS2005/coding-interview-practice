import java.io.*;
import java.util.*;

public class HarshadNumber {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int n =  scan.nextInt();
        int temp = n;
        int sum = 0;

        while(n != 0 )
        {
            int a = n %10;
            sum += a;
            n /= 10;
        }

        if(temp > 0 && temp % sum == 0)
            System.out.println("Harshad Number");
        else
            System.out.println("Not Harshad Number");
    }

}

import java.io.*;
import java.util.*;

public class BirthdayCakeCandles {

    public static void found(int[] a,int key,int n ){

        boolean istrue = false;
        int count = 0;

        for(int i = 0 ; i < n ; i++)
        {
            if(a[i] == key)
                count++;

        }
        System.out.println(count);

    }

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int a[] = new int[n];
        int max = Integer.MIN_VALUE;

        for(int i = 0; i<n ; i ++)
        {
            a[i] = scan.nextInt();
        }

        for(int i = 0 ; i < n ; i++)
        {
            if(a[i] >= max)
                max = a[i];

        }

        found(a,max,n);

    }
}

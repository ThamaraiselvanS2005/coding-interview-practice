import java.io.*;
import java.util.*;

public class TargetLocked {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int a[] = new int[n];

        for(int i = 0; i<n ; i ++)
        {
            a[i] = scan.nextInt();
        }

        int key = scan.nextInt();
        boolean istrue = false;

        for(int i = 0 ; i < n ; i++)
        {
            if(a[i] == key)
            {System.out.println(i);
                istrue = true;
             break;
            }

        }
        if(!istrue)
            System.out.println("-1");

    }
}

import java.io.*;
import java.util.*;

public class WhereAmI {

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
            {System.out.print(i+" ");
                istrue = true;}

        }
        if(!istrue)
            System.out.println("-1");

    }
}

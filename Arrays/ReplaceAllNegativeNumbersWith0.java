import java.io.*;
import java.util.*;

public class ReplaceAllNegativeNumbersWith0 {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int arr[] = new int[n];

        for(int i = 0; i<n ; i ++)
        {
            arr[i] = scan.nextInt();
        }

        for(int i = 0 ; i < n ; i++)
        {
            if(arr[i] < 0 )
                arr[i] = 0;
        }

        for(int i = 0; i<n ; i ++)
        {
            System.out.print(arr[i]+" ");
        }

    }
}

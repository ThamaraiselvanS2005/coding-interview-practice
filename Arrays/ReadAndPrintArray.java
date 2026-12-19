import java.io.*;
import java.util.*;

public class ReadAndPrintArray {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int a[] = new int[n];

        for(int i = 0; i<n ; i ++)
        {
            a[i] = scan.nextInt();
        }

        for(int i = 0 ; i < n ; i++)
        {
            System.out.print(a[i]+" ");
        }
    }
}

/*Input (stdin)

5
10 20 30 40 50
Your Output (stdout)

10 20 30 40 50 */

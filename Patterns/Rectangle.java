import java.util.Scanner;

public class Rectangle {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int r = scan.nextInt();
        int c = scan.nextInt();

        for(int i = 0; i < r ; i++)
        {
            for(int j =0 ;j < c ; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

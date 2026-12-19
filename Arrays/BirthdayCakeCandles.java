import java.util.Scanner;

public class BirthdayCakeCandles {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int tallest = Integer.MIN_VALUE;
        int count = 0;
        for (int i = 0; i < n; i++) {
            int height = input.nextInt();
            if (height > tallest) {
                tallest = height;
                count = 1;
            } else if (height == tallest) {
                count++;
            }
        }
        System.out.println(count);
    }
}

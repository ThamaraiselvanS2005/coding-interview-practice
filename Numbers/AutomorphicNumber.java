import java.util.Scanner;

public class AutomorphicNumber {
    public static void main(String[] args) {
        int n = new Scanner(System.in).nextInt();
        long square = (long) n * n;
        boolean match = n >= 0 && Long.toString(square).endsWith(Integer.toString(n));
        System.out.println(match ? "Automorphic" : "Not automorphic");
    }
}

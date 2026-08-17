import java.util.Scanner;
public class WeirdAlgorithm {
   public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int startingNumber = scanner.nextInt();
        newCoolRecursion(startingNumber);
    }
    public static void newCoolRecursion (long n) {
        System.out.print(n + " ");
        if (n == 1) {
            return;
        }
        if (n % 2 == 0) {
            n /= 2;
        }
        else {
            n = (n * 3) +1;
        }
        newCoolRecursion(n);
    }
}
import java.util.Scanner;
public class FactorialCalculator {
    static long factorialRecursive(int n) {
        if (n == 0 || n == 1)
            return 1;
        else
            return n * factorialRecursive(n - 1);
    }
    static long factorialNonRecursive(int n) {
        long fact = 1;
        for (int i = 2; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }
public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();
        if (number < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            long resultRecursive = factorialRecursive(number);
            long resultNonRecursive = factorialNonRecursive(number);
            System.out.println("Factorial using recursion: " + resultRecursive);
            System.out.println("Factorial using non-recursion: " + resultNonRecursive);
        }
        scanner.close();
    }
}

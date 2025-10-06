/**
 * Prime Number Tester
 *
 * Reads a whole number > 2 and reports whether it is prime.
 * Repeats while the user enters "yes".
 * Uses a simple divisor search starting at 2.
 *
 * @author Omar Asif
 * @version 1.0
 * @since 2025-10-05
 */
import java.util.Scanner;

public class Prime {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String again;

        do {
            System.out.print("Enter a whole number>2 (ie 19) to test if prime: ");
            int n = sc.nextInt();

            if (testForPrime(n)) {
                System.out.println(n + " is prime");
            } else {
                System.out.println(n + " is not prime");
            }

            System.out.print("\nEnter yes to test another number, no to quit. ");
            again = sc.next();
            System.out.println();

        } while (again.equalsIgnoreCase("yes"));

        sc.close();
    }

    /**
     * Tests if a number is prime by checking the divisors starting at 2.
     * Stops early if finds a factor.
     *
     * @param number integer to test (expected > 2)
     * @return true if number is prime; false otherwise
     */
    public static boolean testForPrime(int number) {
        if (number <= 2) {
            return number == 2;
        }

        boolean isPrime = true;
        int i = 2;
        int limit = number / 2 + 1;  

        while (isPrime && i <= limit) {
            if (number % i == 0) {
                isPrime = false;
            } else {
                i++;
            }
        }
        return isPrime;
    }
}

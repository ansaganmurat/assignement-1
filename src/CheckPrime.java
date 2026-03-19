// #3 Prime Number Check
import java.util.Scanner;

public class CheckPrime {
    public static void main(String[] args){
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter the number: ");
            int n = scanner.nextInt();

            if (isPrime(n, 2)) {
                System.out.println("Prime");
            } else {
                System.out.println("Composite");
            }
        }

        public static boolean isPrime(int n, int div) {
            if (n <= 2) {
                return (n == 2);
            }

            if (n % div == 0) {
                return false;
            }

            if (div * div > n) {
                return true;
            }

            return isPrime(n, div + 1);
        }
}

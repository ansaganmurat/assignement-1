// #5 Fibonacci
import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = scanner.nextInt();

        System.out.println(getFibonacci(n));
    }

    public static int getFibonacci(int n){
        if(n <= 0){
            return 0;
        }
        if (n == 1){
            return 1;
        }

        return getFibonacci(n - 1) + getFibonacci(n - 2);
    }
}

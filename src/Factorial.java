// #4 Factorial
import java.util.Scanner;

public class Factorial {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = scanner.nextInt();

        System.out.println(getFactorial(n));

    }
    public static long getFactorial(int n){
        if(n <= 1){
            return 1;
        }
        return n * getFactorial(n-1);
    }
}

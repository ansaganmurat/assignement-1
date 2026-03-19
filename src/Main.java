// #1 Print Digits of a Number
import java.util.Scanner;

public class Main {
       public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       System.out.print("Enter an integer: ");

       printDigit(scanner.nextInt());
       }

    public static void printDigit(int n){
        if (n < 10) {
            System.out.println(n);
            return;
        }
        printDigit(n / 10);

        System.out.println(n % 10);
    }
}
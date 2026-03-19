// #7 Reverse Output
import java.util.Scanner;

public class ReverseOutput {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the quantity: ");

        int n = scanner.nextInt();

        if(n > 0){
            System.out.print("Enter the numbers: ");
            getReverse(n, scanner);
        }
    }

    public static void getReverse(int n, Scanner scanner){
        if (n == 0){
            return;
        }
        int current = scanner.nextInt();

        getReverse(n - 1, scanner);

        System.out.print(current + " ");
    }
}

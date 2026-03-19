// #6 Power Function
import java.util.Scanner;

public class PowerFunction {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number a and power n: ");

        int a = scanner.nextInt();
        int n = scanner.nextInt();

        System.out.println(getPower(a, n));
    }

    public static long getPower(int a, int n){
        if (n == 0){
            return 1;
        }
        return a * getPower(a, n -1);
    }
}

// #2 Average of Elements
import java.util.Scanner;

public class AverageElement {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();

        int totalSum = getSum(scanner, n);

        double average = (double) totalSum / n;

        System.out.println(average);
    }

    public static int getSum(Scanner sc, int count) {
        if (count <= 0) {
            return 0;
        }

        int currentNumber = sc.nextInt();

        return currentNumber + getSum(sc, count - 1);
    }
}

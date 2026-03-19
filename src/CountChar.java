// #9 Count Characters in String
import java.util.Scanner;

public class CountChar {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the string: ");

        String s = scanner.nextLine();
        int result = count(s, 0);
        System.out.print(result);
    }

    public static int count(String s, int n){
        if(n == s.length()){
            return 0;
        }

        return 1 + count(s, n + 1);
    }
}

// #8 Check Digits in String
import java.util.Scanner;

public class CheckDigit {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String s = scanner.nextLine();

        if(isDigit(s, 0)){
            System.out.print("Yes");
        }
        else{
            System.out.print("No");
        }
    }

    public static boolean isDigit(String s, int n){
        if (n == s.length()){
            return true;
        }
        char c = s.charAt(n);

        if(c < '0' || c > '9'){
            return false;
        }

        return isDigit(s, n + 1);
    }
}

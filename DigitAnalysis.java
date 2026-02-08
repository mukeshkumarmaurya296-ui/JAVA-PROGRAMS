import java.util.Scanner;
public class DigitAnalysis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int num = sc.nextInt();
        int reverse = 0;
        int sum = 0;
        int count = 0;
        while (num != 0) {
            int digit = num % 10;     // last digit
            reverse = reverse * 10 + digit;
            sum = sum + digit;
            count = count + 1;
            num = num / 10;           // remove last digit
        }
        System.out.println("Reverse = " + reverse);
        System.out.println("Sum of digits = " + sum);
        System.out.println("Digit count = " + count);
    }
}
import java.util.Scanner;
public class DivideBitwise {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter dividend: ");
        int dividend = sc.nextInt();
        System.out.print("Enter divisor: ");
        int divisor = sc.nextInt();
        if (divisor == 0) {
            System.out.println("Division by zero not allowed");
            return;
        }
        boolean negative = (dividend < 0) ^ (divisor < 0);
        int a = Math.abs(dividend);
        int b = Math.abs(divisor);
        int quotient = 0;
        for (int i = 31; i >= 0; i--) {
            if ((a >> i) >= b) {
                a = a - (b << i);
                quotient |= (1 << i);
            }
        }
        if (negative) {
            quotient = -quotient;
        }
        System.out.println("Quotient = " + quotient);
    }
}
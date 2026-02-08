import java.util.Scanner;
public class MultiplyBitwise {
    // bitwise addition (no + operator)
    static int add(int a, int b) {
        while (b != 0) {
            int carry = a & b;
            a = a ^ b;
            b = carry << 1;
        }
        return a;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int x = sc.nextInt();
        System.out.print("Enter second number: ");
        int y = sc.nextInt();
        // handle sign
        boolean negative = (x < 0) ^ (y < 0);
        x = Math.abs(x);
        y = Math.abs(y);
        int result = 0;
        while (y != 0) {
            if ((y & 1) == 1) {
                result = add(result, x);
            }
            x = x << 1;   // multiply by 2
            y = y >> 1;   // divide by 2
        }
        if (negative) {
            result = add(~result, 1); // make negative (two's complement)
        }
        System.out.println("Product = " + result);
    }
}
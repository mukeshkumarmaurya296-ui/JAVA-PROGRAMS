import java.util.Scanner;
public class SubtractWithoutMinus {
    // bitwise addition method lagaya hunn okk
    static int add(int x, int y) {
        while (y != 0) {
            int carry = x & y;
            x = x ^ y;
            y = carry << 1;
        }
        return x;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        int minusB = add(~b, 1);   // two's complement of b haiii
        int result = add(a, minusB);
        System.out.println("Result = " + result);
    }
}
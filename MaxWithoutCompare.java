import java.util.Scanner;
public class MaxWithoutCompare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        int diff = a - b;
        int max = a - (diff & (diff >> 31));
        System.out.println("Max = " + max);
    }
}
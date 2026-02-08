import java.util.Scanner;
class NumberCheck{
public static void main(String[] args){
Scanner s=new Scanner(System.in);
System.out.print("Enter number: ");
int n=s.nextInt(); // input number
if(n>=0) System.out.println("Positive");
else System.out.println("Negative");
if(n%2==0) System.out.println("Even"); // even check
else System.out.println("Odd");
if(n%5==0 && n%7==0) // divisible by 5 and 7
 System.out.println("Divisible by 5 and 7");
else
 System.out.println("Not divisible by both");
}
}
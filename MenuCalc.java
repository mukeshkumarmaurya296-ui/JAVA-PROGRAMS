import java.util.Scanner;
class MenuCalc{
public static void main(String[] args){
Scanner s=new Scanner(System.in);
System.out.print("Enter first number: ");
double a=s.nextDouble();
System.out.print("Enter second number: ");
double b=s.nextDouble();
System.out.println("1.Add 2.Sub 3.Mul 4.Div 5.Mod");
int ch=s.nextInt(); // user choice
switch(ch){
case 1: System.out.println("Ans = "+(a+b)); break;
case 2: System.out.println("Ans = "+(a-b)); break;
case 3: System.out.println("Ans = "+(a*b)); break;
case 4: System.out.println("Ans = "+(a/b)); break; // division
case 5: System.out.println("Ans = "+(a%b)); break; // modulus
default: System.out.println("Wrong choice");
}
}
}
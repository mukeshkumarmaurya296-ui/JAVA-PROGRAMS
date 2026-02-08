import java.util.Scanner;
class ElectricityBill{
public static void main(String[] args){
Scanner s=new Scanner(System.in);
System.out.print("Units: ");
int u=s.nextInt(); 
double b=0;
if(u<=100) // first 100
 b=u*2;
else if(u<=200) // next 100
 b=100*2+(u-100)*3;
else // above 200
 b=100*2+100*4+(u-200)*5;
b=b+150; // fixed charge haiii
System.out.println("Bill = "+b);
}
}
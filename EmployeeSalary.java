import java.util.Scanner;
class EmployeeSalary{
public static void main(String[] args){
Scanner s=new Scanner(System.in);
System.out.print("Enter basic salary: ");
double b=s.nextDouble(); // basic salary
double hra,da;
if(b>=30000){ // high salary slab
 hra=b*20/100;
 da=b*15/100;
}
else{ // low salary slab
 hra=b*10/100;
 da=b*8/100;
}
double pf=b*12/100; // PF deduction
double net=b+hra+da-pf; // net salary
System.out.println("Net salary = "+net);
}
}
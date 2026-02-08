import java.util.Scanner;
class smartbillingsystem{
public static void main(String[] args){
Scanner s=new Scanner(System.in);
System.out.print("Enter price: ");
double price=s.nextDouble(); // item price input
System.out.print("Enter qty: ");
int qty=s.nextInt(); // quantity input
double total=price*qty; // total bill before discount
double disc=0;
if(total>=2000){ // check discount slab
 if(total>=5000) disc=total*0.10; // 10% discount
 else disc=total*0.05; // 5% discount
}
double amt=total-disc; // amount after discount
double pay=amt+amt*0.18; // add 18% GST
System.out.println("Final amount = "+pay); // final payable
}
}
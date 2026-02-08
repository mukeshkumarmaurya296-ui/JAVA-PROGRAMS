import java.util.Scanner;
class ATMWithdraw{
public static void main(String[] args){
Scanner s=new Scanner(System.in);
System.out.print("Balance: ");
int bal=s.nextInt(); // account balance
System.out.print("Withdraw: ");
int w=s.nextInt(); // withdraw amount
// check: multiple of 100 AND min 1000 balance left
if(w%100==0 && bal-w>=1000)
 System.out.println("Withdrawal Success");
else
 System.out.println("Withdrawal Failed");
}
}
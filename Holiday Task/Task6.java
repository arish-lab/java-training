import java.util.Scanner;
public class Task6{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int deposit=0,withdraw=0;
for(int i=0;i<n;i++){
int amount=sc.nextInt();
if(amount>0)
deposit+=amount;
else
withdraw+=-amount;
}
System.out.println("Total Deposits: "+deposit);
System.out.println("Total Withdrawals: "+withdraw);
System.out.println("Net Amount: "+(deposit-withdraw));
}
}
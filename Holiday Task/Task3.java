import java.util.Scanner;
public class Task3{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
int balance=sc.nextInt();
int amount=sc.nextInt();
if(amount<=0)
System.out.println("Invalid Amount");
else if(amount%100!=0)
System.out.println("Enter Amount in Multiples of 100");
else if(amount>balance)
System.out.println("Insufficient Balance");
else{
balance-=amount;
System.out.println("Withdrawal Successful");
System.out.println("Remaining Balance: "+balance);
}
}
}
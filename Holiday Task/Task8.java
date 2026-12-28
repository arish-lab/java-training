import java.util.Scanner;
public class Task8{
static boolean isArmstrong(int number){
int temp=number;
int digits=String.valueOf(number).length();
int sum=0;
while(temp>0){
int rem=temp%10;
sum+=Math.pow(rem,digits);
temp/=10;
}
return sum==number;
}
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
int number=sc.nextInt();
if(isArmstrong(number))
System.out.println(number+" is an Armstrong Number");
else
System.out.println(number+" is Not an Armstrong Number");
}
}
import java.util.Scanner;
class Employee{
int id;
String name;
double salary,bonus;
void accept(Scanner sc){
id=sc.nextInt();
sc.nextLine();
name=sc.nextLine();
salary=sc.nextDouble();
bonus=sc.nextDouble();
}
double calculateSalary(){
return salary+bonus;
}
void display(){
System.out.println("Employee ID: "+id);
System.out.println("Employee Name: "+name);
System.out.println("Basic Salary: "+(int)salary);
System.out.println("Bonus: "+(int)bonus);
System.out.println("Total Salary: "+(int)calculateSalary());
}
}
public class Task11{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
Employee e=new Employee();
e.accept(sc);
e.display();
}
}
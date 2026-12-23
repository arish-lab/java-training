
class Employee{
    private String ID;
    private String Name;
    private int WorkingDays;
    private int Persent;
    private int Absent;
    static int Maxpersent=0;
    static int  MaxAbsent =0;
    static String PresentEmployee = "";
    static String AbsentEmployee = "";
    
    public Employee(String iD, String name, int workingDays, int persent) {
        this.ID = iD;
        this.Name = name;
        this.WorkingDays = workingDays;
        this.Persent = persent;
        this.Absent = workingDays-Persent;
         if (Persent>Maxpersent) {
            Maxpersent=Persent;
            PresentEmployee=Name;
        }
        if (Absent>MaxAbsent) {
            MaxAbsent=Absent;
            AbsentEmployee=Name;
        }
        
    }
    public Employee(){
         this.ID = "";
        this.Name = "";
        this.WorkingDays = 30;
        this.Persent = 0;
        this.Absent = 0;

    } 
    
    void DisplayEmployee(){
        System.out.println("Employee id :"+ID);
        System.out.println("Employee Name :"+Name);
        System.out.println("Employee WorkingDays :"+WorkingDays);
        System.out.println("Employee Persent :"+Persent);
        System.out.println("Employee Absent :"+Absent);

    }
    static void Maxpersent() {
        System.out.println("Highest Present Employee: " + PresentEmployee);
        System.out.println("Highest Present Days: " + Maxpersent);

        System.out.println("Highest Absent Employee: " + AbsentEmployee);
        System.out.println("Highest Absent Days: " + MaxAbsent);
    }  
    
    }        

public class Employeedetail {
    public static void main(String[] args) {
        Employee E1 = new Employee("101","Arish",30,20);
        E1.DisplayEmployee();
        Employee E2 = new Employee("102","Kishore",30,16);
         E2.DisplayEmployee();
        Employee E3 = new Employee("105","Mari",30,10);
         E3.DisplayEmployee();
        Employee.Maxpersent();
        

        
    }
    
}

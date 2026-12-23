class person{
    private String Name;
    private String ID;
    private boolean patient;
    public person(String name, String iD, boolean patient) {
        this.Name = name;
        this.ID = iD;
        this.patient = patient;
    }
    public String getName() {
        return Name;
    }
    public String getID() {
        return ID;
    }
    public boolean isPatient() {
        return patient;
    }

    
    
}
class patient extends person{
     private String Diagnosis;
     private int Payment;
     public patient(String name, String iD, boolean patient, String diagnosis, int payment) {
        super(name, iD, patient);
        this.Diagnosis = diagnosis;
        this.Payment = payment;
     }
void DisplayResult(){
    System.out.println();

}
    
     


}



public class Hospital{
    public static void main(String[] args) {
        
    }
}
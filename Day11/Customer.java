                                                                                                
interface Vehicle {
    void show();
    
}
class  Pulsar implements Vehicle {
    private String name;
    private String Model;
    private double Mileage;
    private double price;

    
    public Pulsar(String name,String model,double mileage,double price){
        this.name=name;
        this.Model=model;
        this.Mileage=mileage;
        this.price=price;
    }
    @Override
    public void show(){
        System.out.println("The vehicle name: "+name);
        System.out.println("The vehicle model: "+Model);
        System.out.println("The vehicle Mileage: "+Mileage);
        System.out.println("The vehicle price: $"+price);
    }
}
public class Customer{

    public static void main(String[] args) {
        Vehicle v1=new Pulsar("Pulsar-150","2006",60.5,1239.69);
        v1.show();


    }
}
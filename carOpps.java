class Car{
    String brand;
    int model;
    double price;


    Car(String brand,int model,double price){
        this.brand=brand;
        this.model=model;
        this.price=price;
    }

    void displayDetails(){
        System.out.println("Brand="+brand);
        System.out.println("Model="+model);
        System.out.println("Price="+price);
    }




}



public class carOpps {
    public static void main(String[] args) {
        Car c1=new Car("BMW",2025,100000);
        Car c2=new Car("Rolls-royce",2026,1000000000);

        System.out.println("Car 1 details:- ");
        c1.displayDetails();

        System.out.println("\nCar 2 details:-");
        c2.displayDetails();

        
        
    }
    
}

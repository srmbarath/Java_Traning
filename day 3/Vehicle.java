// Q3

//create a parent class vehicle attribute brand and speed also method
//start and display information
//create a two child class vehicle one is car (no.of rows) second is bike(has gear) 
// apply use parameterize constructor display all details of vehicle

class Vehicle 
{
    int speed;
    String brand;

    Vehicle(String brand,int speed)
    {
        this.speed=speed;
        this.brand=brand;
    }
    void start()
    {
        System.out.println("Starting");
    }
    void display()
    {
        System.out.println("Brand: "+brand);
        System.out.println("Spped:"+speed);
    }
}
class Car extends Vehicle
{
    int r;
    Car(int speed,String brand,int r)
    {
        super(brand, speed);
        this.r=r;
    }
    void display()
    {
        super.display();
        System.out.println("Row "+r);
    }
}
class Bike extends Vehicle
{
    int g;
    Bike(int speed,String brand,int g)
    {
        super(brand,speed);
        this.g=g;
    }
    void display()
    {
        super.display();
        System.out.println("Gear :"+g);
    }
    public static void main(String[] args) 
    {
        Car c=new Car(234,"BMW",8);
        Bike b=new Bike(123,"RE",5);
        c.start();
        c.display();
        b.start();
        b.display();
    }
}
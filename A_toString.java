package toString.VehicleClass;

/*
Example of using toString()
*/
public class A_toString
{
    public static void main(String[] args)
    {
        Vehicle mycar = new Vehicle("Toyota");
        System.out.println(mycar);  // in the background it looks like this: System.out.println(mycar.toString());
    }
}

class Vehicle
{
    public String make;

    // Constructor
    public Vehicle(String make)
    {
        this.make = make;
    }

    public String toString()
    {
        return "I am a " + make;
    }
}
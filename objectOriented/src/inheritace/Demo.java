package inheritace;

/** Inheritance
            1: code reusability
            2: extensibility
            3: maintainability

         Reusing and extending existing  code by inheriting properties and methods from a parent class.
          Vehicle -> Car (is a relationship) (Single Inheritance)
          Vehicle -> Car ->ElectricCar (is a relationship) (Multilevel Inheritance)

          vehicle (Hierarchical Inheritance)
                Bike     Truck

          Vehicle   (Hybrid Inheritance)
               Bike         Truck
                ElectricCar

       AVOIDING  DUPLICATION
  * **/

class Vehicle{
    int speed;

    void displayDetails(){
        System.out.println(speed + " " + speed);
    }
}

class Car extends Vehicle{
    int numDoors;
    void displayCarDetails(){
        displayDetails();
        System.out.println( "doors " + numDoors);
    }

}
//Multiple level inheritance
class ElectricCar extends Car{
     int batteryCapacity;

    void displayElectricCarDetails(){
        displayCarDetails();
        System.out.println("Battery Capacity " + batteryCapacity + "kWh");
    }
}

//Hierarchical Inheritance
class Bike extends Vehicle{
    int numWheels;

    void displayBikeDetails(){
        displayDetails();
        System.out.println("Wheels " + numWheels);
    }
}

class Truck extends Vehicle{
    int numWheels;
    int numDoors;
    int loadCapacity;

    void displayTruckDetails(){
        displayDetails();
        System.out.println("Wheels " + numWheels);
        System.out.println("Doors " + numDoors);
        System.out.println("Load  Capacity" + loadCapacity);
    }
}

//Hybrid  Inheritance

public class Demo {

	public static void main(String[] args) {
		
		AdvanceCalculator obj = new AdvanceCalculator();
        int r1 = obj.add(4, 5);
        int r2 = obj.sub(7, 3);
        int r3 = obj.multi(6, 3);
        int r4 = obj.div(12, 3);
        
        
        System.out.println(r1 + " " + r2 + " " + r3 + " " + r4);

        System.out.println("Singe Inheritance");

        Car c = new Car();
        c.speed = 100;
        c.numDoors = 4;
        //c.displayDetails();
        System.out.println(c.speed + " " + c.numDoors);
        c.displayCarDetails();

        System.out.println("Multiple  Inheritance");

        ElectricCar ec = new ElectricCar();
        ec.speed = 120;
        ec.numDoors = 2;
        ec.batteryCapacity = 50;
        ec.displayElectricCarDetails();

        System.out.println("Hierachal   Inheritance");

        Bike bike = new Bike();
        bike.numWheels = 2;
        bike.speed = 60;
        bike.displayBikeDetails();

        Truck truck = new Truck();
        truck.numWheels = 6;
        truck.numDoors = 2;
        truck.loadCapacity = 1000;
        truck.displayTruckDetails();

        System.out.println("Hybrid Inheritance");

	}

}

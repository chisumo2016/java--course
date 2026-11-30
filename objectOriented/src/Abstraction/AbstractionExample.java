package Abstraction;

import java.util.List;

abstract class Car {
      /*Partial abstract*/
    abstract void startCar();

    void playMusic(){
        System.out.println("playing music .........");
    }
}



/*Child will make an implementation from superclass*/
class Tesla extends Car{
    void startCar(){
        System.out.println("Tesla starts with a push button.");
    }
}

class BMW extends Car{
    void startCar(){
        System.out.println("BMW starts with a key.");
    }
}

class Audi extends Car{
    void startCar(){
        System.out.println("Audi starts with a key.");
    }
}
public class AbstractionExample {
    public  static  void main(String[] args) {
        Car car = new Tesla();
        car.startCar();
        car.playMusic();

        //LIST IS INTEFACE - JAVA
        List<Car> cars = List.of(new Tesla(), new BMW(), new Audi());
        for(Car c : cars){
            c.startCar();
        }
    }
}

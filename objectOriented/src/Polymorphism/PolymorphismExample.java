package Polymorphism;
/*

   Polymprphism allows the same action or method to work in different ways depending on the object it is applied to.
   Types of   Polymprphism
     Run Time
     Compile Time

     Animal Class
          speak()

        Dog         Cat
        speak()   speak()

        Method Overriding,runtime polymorphism is the type of polymorphism where the method is overridden in the subclass.

        Animal can behave differently based on the type of animal.

        SAME OBJECT BUT DIFFERENT BEHAVIOR
                Animal animal = new Dog();
                   animal.speak();

                Animal cat= new Cat();
                   cat.speak();

      WE CALL RUNTIME POLYMORPHISM (DYNAMIC POLYMORPHISM) OR METHOD OVER-RIDING


      2 : COMPILE RUNTIME

                                                 Theater
                                                    |
                                                    |
                    |----------------------------Ticket--------------------------|
                  BookTicket(number)               |                            bookTicket(number,"VIP")
                                                   |
                                                   |
                                                   |
                                                 bookTicket(number,"VIP",discount_code)
 */

class Animal {
    public void speak() {
        System.out.println("Animal Sound");
    }
}

//Method Overring
class Dog extends Animal{
    @Override
    public void speak() {
        System.out.println("Dog Barks");
    }
}

class Cat extends Animal{

    @Override
    public void speak() {
        System.out.println("Cat Meows");
    }
}


public class PolymorphismExample {

    public static void main(String[] args) {
           Animal animal = new Dog();
           animal.speak();

           Animal cat= new Cat();
           cat.speak();



    }
}

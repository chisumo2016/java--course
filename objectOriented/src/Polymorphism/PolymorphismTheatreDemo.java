package Polymorphism;
/*
   COMPILE TIME POLYMORPHISM OR STATIC BINDING/EARL BINDING
   Java knows which method to resolves at compile time

   METHODS  OVERLOADING - Giving more responsibility to do on same method, put extra responsibility on same method

   Method Overloading is compile time polymorphism
   Overloading = Compile-Time Polymorphism(Decision made at compile time)
   Overriding = Runtime Polymorphism (Decision made at Run time)

   Different Parameters List:
    The number ,type or order of parameters must differ
      . Number: add(int a) vs add(int a, int b)
        . Type: add(int a) vs add(double a)
        . Order: add(int a, double b) vs add(int a, int b)

   Return type doesnt mather
      void show(){} - valid
      int  show(){} - compile error: duplicate method

      code reusability
      flexibility
      maintained
      readability and modularity
  */

class Theatre{
    void bookTicket(Integer count){
        System.out.println("Booked " + count + " tickets");
    }

    void bookTicket(String count){
        System.out.println("Booked " + count + " tickets");
    }

    void bookTicket(Integer count, String seatType){
        System.out.println("Booked " + count + " " +  seatType + " tickets");
    }

    void bookTicket(String seatType, Integer count){
        System.out.println("Booked " + count + " " +  seatType + " tickets");
    }

    void bookTicket(Integer count, String seatType, String discountCode ){
        System.out.println("Booked " + count + " " +  seatType + " tickets" + "Discount" + discountCode);
    }
}

public class PolymorphismTheatreDemo {
    public static void main(String[] args) {

        Theatre theatre = new Theatre();
        theatre.bookTicket(5);
        theatre.bookTicket("5");
        theatre.bookTicket(5,"VIP");
        theatre.bookTicket("VIP" ,5);
        theatre.bookTicket(5,"VIP","DISCOUNT10");
    }
}

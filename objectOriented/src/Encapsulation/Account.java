package Encapsulation;
/*
   Encapsulation ,data hiding, security
   restrict access to the class members and modify our data

   Call Encapsulation
   public class Account{

    private double balance;
   public  void setBalance(double balance){
        //validation
        if (balance >= 0){
            this.balance = balance;
        }else {
            System.out.println("Invalid balance! Balance cannot be negative.");
        }
    }

     public double getBalance(){
        return this.balance;
     }
   }


 */
public class Account {
    /*accessible anywhere in and out the package*/
    private double balance;
    protected String name; /*accessible in the same class or same package not oustide the class*/
    int age;  // default can be accessed in the same class , cant be accessed outside the package
    private  int amount; // private can be accessed only in the same class or subclass


    public static void main(String[] args) {
        Account account = new Account();
        account.balance = 1000.0;
        account.name = "John";
        account.age = 20;
        System.out.println(account.balance);
        System.out.println(account.name);
        System.out.println(account.age);


    }

    //call access balance
    public  void setBalance(double balance){
        //validation
        if (balance >= 0){
            this.balance = balance;
        }else {
            System.out.println("Invalid balance! Balance cannot be negative.");
        }
    }

     public double getBalance(){
        return this.balance;
     }
}

class Main{
    public static void main(String[] args) {
        Account account = new Account();
        //account.balance = 1000.0;
        //System.out.println(account.balance);
        account.name ="John";
        account.age = 2;

        account.setBalance(1000.0); //-1000000
        account.getBalance();



    }
}

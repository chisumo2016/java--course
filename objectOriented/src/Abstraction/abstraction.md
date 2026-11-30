# ABSTRACTION - 4 

    what is abstraction
    why is abstraction Important ?
    How tO Archive Abstraction in Java
    Abstract Classes
    Implementation

    1: ABSTRACTION
         Is a process of hiding Implementation details from the user and showing only functionality to the user
         It is important because it helps in reducing complexity and increasing reusability

           Example
                                            user (interact car)
                                              |
                                              |
                                              |

                                          Car(ENTITY) starCar() , provide the abstraction
              |---------------------------------------------------                               
              |                              |                   |                           
              |                              |                   |                           
            Tesla                            BMW                 Audi
            (engine)                        (engine)             (engine)
            starCar() hidden
            childClass will implemnet the starCar() method

    2: Why is abstraction important ?
        . Reduce Complexity  : The user doesnt need to know how the feature is implemented .
        . Increase Maintainability : Changes in implementation do not affect the user.
        . Improve security  : Only necessary details are exposed, reducing the risk of misuse.

    3: How to achieve abstraction in Java ?
         Two ways
         1: Abstract Classes (partial abstraction)
                abstract class Car {
                    
                        abstract void startCar();
                    
                        void playMusic(){ // non abstract method
                            System.out.println("playing music .........");
                        }
                    }
                
         2: Interfaces  (fully)

    4 INTERFACES - JAVA 8

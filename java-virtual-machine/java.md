# JAVA
     Platform independent
     Frameworks support (Spring, Spring Boot)

        High Level Language (For Humans)<------------------------------->Low Level Language (For Machines eg PC)

        Java Code                       ---------------------------- > Object Code   (0000 1111 0101 1111

        ......print("Hello World")      Compile = transform source code into machine code
        .java file extension

       java code isnt understandable by any machines  , we need to convert into low level language to be understood by machines

     
      Java code ------(Compiler) ------>Byte code (.class file extension)-------> JVM -------->Object Code (0000 1111 0101 1111)

     
      Class Loader
      JVM Memory
         Method Area
         Heap
         Stack
         PC Register
         Native Method Stack
          |
      Execution Engine <----> Native Method Interface <----> Native Method Libraries

    Input to Jvm | 
     we compile with javac hello.java
      1: Java compiler compiles .java files
      2: .class files will be created
      3: JVM picks up .class files

    Class Loader (Responsible for 3 activities)
        1: Loads .class files into memory
                Reads .class files from disk
                Generate binary data
                Save infor in METHOD AREA

        What info is saved in method area?
            01: The full qualified name of the loaded class and its immdiate parents class
            02: Whether the ".class" file is related to Class or Interface or Enum .
            03: Modifier , Variables and Method info etc


        2: Linking .class files with other .class files
             01: VERIFICATION
                 Ensure correctness of .class files -> Checke for format -> java.lang.VerifyError if verification fails
             02: PREPARATION
                  Allocates memory for static members -> Initialize  memory to default values
             03: RESOLUTION
                 Transform symbolic references into direct references

        3: Initializes .class files
             Static variables are assigned wit values  (x)
             Execute from top to bottom


        TYPES OF CLASS LOADER
            01: BOOTSTRAP CLASS LOADER
                  Loads classes from bootstrap class path
                    eg . "JAVA_HOME/JRE/LIB"
            02: EXTENDS CLASS LOADER
                  Child of bootstrap class loader
                  Loads classes from extension class path
                    eg . "JAVA_HOME/JRE/LIB/EXT"
            03: APPLICATION/SYSTEM CLASS LOADER
                  A: Child of the extension class loader
                  B: Load classes from application class path
                  C: Environment Variable which mapped to java.class.path


    J V M MEMORY  
       Class Data           Obect Data              Runtime Stacks          PC Registers    Native Method Stack
        METHOD AREA         HEAP AREA               STACK AREA 

        static blocks/       instance variables      method call variables  
       ( static variable ,references )

      1: METHOD AREA  
           Class level information is stored .
           className,parentName,methods,variables info
           Only 1 Method area per JVM
           Shared resource

      2: HEAP AREA { OOP }
          Info of all objects is stored
          One heap area per JVM
          Shared resource

      3: STACK AREA
           One runtime stack of every thread is stored here
           Every block of stack (activation record/stack frame) is stored method calls
           Runtime stack will be destroyed when thread is destroyed
           Not a shared resource

      4 PC Registers
          Stores address of current execution instruction of thread
          Each thread have separete pc register

      5 Native Method Stack (is the method which return other language and intergrated inside Java code eg c++)
          Stores native method info
          Separate native stack for every thread

    EXECUTION ENGINE ( 0000 1111 0101  1001)
         Execute byte code
         Classified in 3 parts
              1 . Interpreter
                    Interprets byte code line by line and execute it

                    Disadvantage eg (call 1000 interpretations)
                        If a method is called multipe times, interpretation multiple times .

                    To overcome this problem JIT compiler is used

              2 . Just In Time Compiler
                     Increases efficiency of interpreter.
                     JIT direct native code to avoid re interpretation

              3 . Garbage Collector
                  if the object is in memory and doesnt used will be removed 
                   Destory unused objects 
                   Destory un-referenced objects 
    JAVA NATIVE INTERFACE (JNI)
        Interface interacts with native libraries


    NATIVE METHOD LIBRARIES
        Collection of the Native Libraries(C,C++) which are required by the Execution Engine
        Native Method Libraries are libraries which are required by JVM to interpret the code which is written in other languages and integrated inside Java code.
            eg C++ , C ETC




        

    
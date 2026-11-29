# JAVA STREAMS - JAVA 8
    what is streams ?
       Pipeline through which data  will flow

       input
       Arrays      ----> Streams  --->  {Operaion1 ---> Operation2---->Operation3} Intermediate Operations (Lazy)
       Collections                                           |
                                                             |
                                                             |
    
                                                At end  Terminal Operations ----> (output)

    Stream are lazy in Nature
    Pipeline will be created .Not Triggered 
    Terminal Operations will be triggered the Pipeline

    Intermediate  and terminal operations (how it will look inside the pipeline)

             input
       Arrays      ----> Streams  --->  {Operaion1 ---> Operation2---->Operation3} Intermediate Operations (Lazy)
       Collections                                           |
                                                             |
                                                             |
    
                                                At end  Terminal Operations ----> (output)

    How to convert Arrays to streams - Done 
    Intermediate operations
       - Filter  - act as gate  - done
       - Map     - ACT AS TRANSFORMER 
            ----------------------------------------
                a------------------------>A
            ---------------------------------------
                b------------------------>B
       - Reduce  (a + b) is terminal operation it return some results
             0
             --------------------------------------------------------------------------------
             1   0 + 1 = 1
             --------------------------------------------------------------------------------
             2              1 + 2 = 3
             --------------------------------------------------------------------------------
             3                              3 + 3 = 6
             --------------------------------------------------------------------------------
             4              6 + 4 = 10
             --------------------------------------------------------------------------------
             5                              10 + 5 = 15
             --------------------------------------------------------------------------------
           
       - FlatMap  -- reduce into one object 6 elements - done
       - Peek     -  print the elements without modifying the stream
       - Distinct  - Filter out duplicate elements    
       - Sorted    - Sort an elements in ascending order
       - Skip     - Skip the first n elements
       - Limit     - ist will limit the number of elements in the stream block the rest of element

    Terminal operations
        - Collect  : Collect will collect the elements in the stream into a collection
            . groupingBy  
            . PartioningBy
            
        -Min
        -Max
        -FindFirst  Get the first element of a stream after performing the operation
        -AnyMatch   Check if any element in a stream matches the given condition
        -Count  Count the number of elements in a stream
        -Sum      Get the sum of all elements in a stream after performing the operation
    -Parellel Stream  very faster 
    -When to use Sequencial Stream and Parellel Stream ? For large data /complex operations use Parellel Stream

        codeSnippet.java
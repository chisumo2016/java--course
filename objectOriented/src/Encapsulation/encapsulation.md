# ENCAPSULATION CONCEPT- 3
    . Packages
    . Access Modifiers
    . Encapsulation

    1 .Packages in Java
        What are Packages in Java?
        are like folders in a file system that help organize your code .
        The group related clases and interface to improve code modularity and reusability

     Types of Packages
        Built-in-Packages: Java predefined pakages (eg java.util, java.io, etc.)
        User-defined-Packages: Packages created by the user to organize their own code.

    2: Access Modifiers
         . Public
         . Private  - inside class and outside the package through inheritance via subclass
         . Protected
         . Default


        Modifiers         Within Class    Within Package    Outside Package(Subclass)   Ouside Package()
        . Private          Yes             No                   No                              No
        . Default          Yes             Yes                  No                              No
        . Protected        Yes             Yes                  Yes                             No
        . Public           Yes             Yes                  Yes                             Yes

    3 Encapsulation
        getter and setter methods


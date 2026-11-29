package jvmTest;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
/*
   A Java program to demonstrate working of a Class type object created by JVM to represents .class file in memory
 */
public class Test {

    public  static  void main(String[] args) {

        Student s1 = new Student();


        /*Getting hold of Class*/
        /*Object created by JVM*/
        Class c1  = s1.getClass();


        /*Printing type of object using c1*/
        System.out.println(c1.getName());

        /*Getting all method */
        Method[] m = c1.getDeclaredMethods();
        for (Method temp : m) {
            System.out.println(temp.getName());
        }

        /*Getting all fields in an array*/
        Field[] f = c1.getDeclaredFields();
        for (Field temp2 : f) {
            System.out.println(temp2.getName());
        }

        /**/
         //System.out.println(Test.class.getClassLoader());
        /**/


   }

   class Dog
   {

   }
}



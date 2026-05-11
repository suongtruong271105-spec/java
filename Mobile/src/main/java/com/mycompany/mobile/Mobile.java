/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mobile;

/**
 *
 * @author admin
 */
 

    
public class Mobile {
String name = "Animal";
public void speak() {
System.out.println("generic speak!");
}
    public static void main(String[] args) {
 Mobile animal1 = new Mobile();
Mobile animal2 = new Dog();
Dog dog = new Dog();
System.out.println(animal1.name + " " + animal2.name +" " + dog.name);   
    }}
class Dog extends Mobile {
String name = "Dog";
public void speak() {
System.out.println("dog speak!");
}
}
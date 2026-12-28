
package Inheritance;

/*
 * Author: Shivangi Singh
 * Program: Animal
 *
 * Explanation:
 * This program demonstrates inheritance and method overriding.
 * Animal is the superclass containing common attributes name and age.
 * Dog, Cat, and Bird are subclasses that inherit from Animal.
 * Each subclass overrides the makeSound() method to provide
 * its own implementation.
 * The main() method demonstrates polymorphism by storing
 * different subclass objects in Animal references and calling
 * the overridden makeSound() method.
 */

class AnimalHierarchy {

    // Declare common attributes of all animals
    protected String name;
    protected int age;

    // Create a constructor to initialize animal details
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Define a method that can be overridden by subclasses
    public void makeSound() {
        System.out.println("Animal makes a sound.");
    }

    // Display common animal details
    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Dog extends AnimalHierarchy {

    // Create a constructor for Dog
    public Dog(String name, int age) {
        super(name, age);
    }

    // Override makeSound() for Dog
    @Override
    public void makeSound() {
        System.out.println("Dog barks: Woof Woof!");
    }
}

class Cat extends AnimalHierarchy {

    // Create a constructor for Cat
    public Cat(String name, int age) {
        super(name, age);
    }

    // Override makeSound() for Cat
    @Override
    public void makeSound() {
        System.out.println("Cat meows: Meow Meow!");
    }
}

class Bird extends AnimalHierarchy {

    // Create a constructor for Bird
    public Bird(String name, int age) {
        super(name, age);
    }

    // Override makeSound() for Bird
    @Override
    public void makeSound() {
        System.out.println("Bird chirps: Tweet Tweet!");
    }
}

public class AnimalHierarchy {

    public static void main(String[] args) {

        // Create an array of Animal references
        AnimalHierarchy[] animals = new AnimalHierarchy[][3];

        // Store different subclass objects in the array
        animals[0] = new Dog("Bruno", 3);
        animals[1] = new Cat("Kitty", 2);
        animals[2] = new Bird("Tweety", 1);

        // Iterate through all animal objects
        for (AnimalHierarchy animal : animals) {

            // Display common animal details
            animal.displayDetails();

            // Call overridden method based on actual object type
            animal.makeSound();

            System.out.println();
        }
    }
}


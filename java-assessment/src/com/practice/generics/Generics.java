package com.practice.generics;

import java.util.ArrayList;
import java.util.List;

public class Generics {

    public static void main(String[] args) {
        List<Dog> dogs = new ArrayList<>();
        dogs.add(new Dog());
        dogs.add(new GermanShepherd());

        readDogs(dogs);

        List<Animal> animals = new ArrayList<>();
        addDogs(animals);

        System.out.println(animals.size());
    }

    public static void readDogs(List<? extends Dog> dogs) {
        for (Dog dog : dogs) {
            System.out.println(dog.getClass().getSimpleName());
        }

        // This will not compile:
        // dogs.add(new Dog());
    }

    public static void addDogs(List<? super Dog> dogs) {
        dogs.add(new Dog());
        dogs.add(new GermanShepherd());

        // This will not compile:
        // Dog dog = dogs.get(0);
    }
}
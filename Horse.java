/**
 * Class: CMSC203
 * Assignment: 6
 * Student: Arbaz Saghir
 * Description: Represents a circus horse.
 * Platform/compiler: Java 21
 */
import java.util.Objects;

public class Horse implements Animal, Cloneable {
    private String name;
    private int age;
    private String species;
    private String color;

    /** Initializes the animal's attributes. */
    public Horse(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
    public void move() {
        System.out.println(name + " gallops.");
    }

    @Override
    public void makeSound() {
        System.out.println(name + " neighs.");
    }

    @Override
    public String getName() { return name; }

    @Override
    public int getAge() { return age; }

    /** Returns a separate animal with the same attributes. */
    @Override
    public Horse clone() {
        return new Horse(name, age, species, color);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;
        Horse animal = (Horse) other;
        return age == animal.age && Objects.equals(name, animal.name)
                && Objects.equals(species, animal.species)
                && Objects.equals(color, animal.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age, species, color);
    }

    @Override
    public String toString() {
        return String.format("Name: %s\nAge: %d\nSpecies: %s\nColor: %s", name, age, species, color);
    }
}

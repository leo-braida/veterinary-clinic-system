package com.veterinary;

public class Animal {
    private final String name;
    private final String species;
    private final String breed;

    public Animal(String name, String species, String breed) {
        this.name = name;
        this.species = species;
        this.breed = breed;
    }

    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public String getBreed() {
        return breed;
    }
}

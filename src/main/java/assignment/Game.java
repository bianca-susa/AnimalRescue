package assignment;

public class Game {
    Adopter adopter;
    Animal animal;
    Vet vet;

    public Game()
    {

    }
    public Game(Adopter adopter, Animal animal, Vet vet) {
        this.adopter = adopter;
        this.animal = animal;
        this.vet = vet;
    }

    public Adopter getAdopter() {
        return adopter;
    }

    public void setAdopter(Adopter newAdopter) {
        this.adopter = newAdopter;
    }

    public Animal getAnimal() {
        return animal;
    }

    public void setAnimal(Animal newAnimal) {
        this.animal = newAnimal;
    }

    public Vet getVet() {
        return vet;
    }

    public void setVet(Vet newVet) {
        this.vet = newVet;
    }
}

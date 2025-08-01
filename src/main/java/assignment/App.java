package assignment;

import java.util.Date;

public class App {
    public static void main(String[] args) {
        Adopter adopter = new Adopter("Adopter1", 1000);
        Animal animal = new Animal("Animal1", 10, 10, 5, 9 , "favoriteFood1", "favoriteActivity1");
        AnimalFood animalFood = new AnimalFood("animalFood1", 100, 500, new Date("08/09/2027"), 12);
        RecreationalActivity recreationalActivity = new RecreationalActivity("recreationalActivity1");
        Vet vet = new Vet("vet1", "specialization1");
        Game game = new Game(adopter, animal, vet);
    }
}
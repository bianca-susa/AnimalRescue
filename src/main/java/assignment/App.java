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

        Adopter adopter1 = new Adopter();
        adopter1.setName("adopter1Name");
        adopter1.setAvailableMoney(2500);

        Animal animal1 = new Animal();
        animal1.setName("animal1Name");
        animal1.setAge(5);
        animal1.setHealthLevel(9);
        animal1.setHungerLevel(3);
        animal1.setStateOfMindLevel(8);
        animal1.setFavoriteFood("favoriteFood1");
        animal1.setFavoriteRecreationalActivity("favoriteActivity1");

        AnimalFood animalFood1 = new AnimalFood();
        animalFood1.setName("animalFood1Name");
        animalFood1.setPrice(250);
        animalFood1.setQuantity(1000);
        animalFood1.setExpirationDate(new Date("07/08/2030"));
        animalFood1.setStockAvailability(10);

        RecreationalActivity recreationalActivity1 = new RecreationalActivity();
        recreationalActivity1.setName("recreationalActivity1Name");

        Vet vet1 = new Vet();
        vet1.setName("vet1Name");
        vet1.setSpecialization("specialization1");

        Game game1 = new Game();
        game1.setAdopter(adopter1);
        game1.setAnimal(animal1);
        game1.setVet(vet1);
    }
}
package assignment;

import java.util.Date;
import java.util.concurrent.ScheduledThreadPoolExecutor;

public class App {
    public static void main(String[] args) {
        Animal animal = new Animal();
        animal.eat(); animal.sleep(); animal.play();

        Dog dog = new Dog();
        dog.setName("Buddy");
        dog.setAge(10);
        dog.setWeight(15);
        dog.setFavoriteFood("Buddy's favorite food");
        dog.setFavoriteRecreationalActivity("Buddy's favorite recreational activity.");
        dog.setHealthLevel(10);
        dog.setHungerLevel(5);
        dog.setStateOfMindLevel(9);

        dog.sleep(); dog.eat(); dog.play();

        Cat cat = new Cat();
        cat.setName("Toto");
        cat.setAge(5);
        cat.setWeight(7);
        cat.setFavoriteFood("Toto's favorite food");
        cat.setFavoriteRecreationalActivity("Toto's favorite recreational activity.");
        cat.setHealthLevel(10);
        cat.setHungerLevel(8);
        cat.setStateOfMindLevel(10);

        cat.sleep(); cat.eat(); cat.play();

        Duck duck = new Duck();
        duck.sleep(); duck.eat(); duck.play();

        AnimalFood animalFood = new AnimalFood();
        animalFood.displayInfo();

        DryAnimalFood dryAnimalFood = new DryAnimalFood();
        dryAnimalFood.setExpirationDate(new Date("07/07/2026"));
        dryAnimalFood.isExpired();
        dryAnimalFood.setStockAvailability(0);
        dryAnimalFood.isAvailable();
        dryAnimalFood.displayInfo();

        WetAnimalFood wetAnimalFood = new WetAnimalFood();
        wetAnimalFood.setExpirationDate(new Date("03/02/2020"));
        wetAnimalFood.isExpired();
        wetAnimalFood.setStockAvailability(9);
        wetAnimalFood.isAvailable();
        wetAnimalFood.displayInfo();

        Adopter adopter = new Adopter();
        adopter.adoptAnimal();
        adopter.feedAnimal();
        adopter.playWithAnimal();

        TemporaryAdopter temporaryAdopter = new TemporaryAdopter();
        temporaryAdopter.setName("John");
        temporaryAdopter.adoptAnimal();
        temporaryAdopter.feedAnimal();
        temporaryAdopter.playWithAnimal();

        PermanentAdopter permanentAdopter = new PermanentAdopter();
        permanentAdopter.setName("Jack");
        permanentAdopter.adoptAnimal();
        permanentAdopter.feedAnimal();
        permanentAdopter.playWithAnimal();

        Vet vet = new Vet();
        vet.consultAnimal();

        InternVet internVet = new InternVet();
        internVet.setName("Mary");
        internVet.setSpecialization("canine");
        internVet.consultAnimal();

        SeniorVet seniorVet = new SeniorVet();
        seniorVet.setName("Anna");
        seniorVet.setSpecialization("feline");
        seniorVet.consultAnimal();

        RecreationalActivity recreationalActivity = new RecreationalActivity();
        recreationalActivity.startActivity();

        IndoorRecreationalActivity indoorRecreationalActivity = new IndoorRecreationalActivity();
        indoorRecreationalActivity.setName("Indoor fetch");
        indoorRecreationalActivity.startActivity();

        OutdoorRecreationalActivity outdoorRecreationalActivity = new OutdoorRecreationalActivity();
        outdoorRecreationalActivity.setName("Obstacle course");
        outdoorRecreationalActivity.startActivity();
    }
}
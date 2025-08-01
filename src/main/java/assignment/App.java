package assignment;

import java.util.Date;
import java.util.concurrent.ScheduledThreadPoolExecutor;

public class App {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.setName("Buddy");
        dog.setAge(10);
        dog.setWeight(15);
        dog.setFavoriteFood("Buddy's favorite food");
        dog.setFavoriteRecreationalActivity("Buddy's favorite recreational activity.");
        dog.setHealthLevel(7);
        dog.setHungerLevel(5);
        dog.setStateOfMindLevel(9);

        dog.sleep(); dog.eat(); dog.play();

        Cat cat = new Cat();
        cat.setName("Toto");
        cat.setAge(5);
        cat.setWeight(7);
        cat.setFavoriteFood("Toto's favorite food");
        cat.setFavoriteRecreationalActivity("Toto's favorite recreational activity.");
        cat.setHealthLevel(8);
        cat.setHungerLevel(8);
        cat.setStateOfMindLevel(10);

        cat.sleep(); cat.eat(); cat.play();

        Duck duck = new Duck();
        duck.sleep(); duck.eat(); duck.play();

        DryAnimalFood dryAnimalFood = new DryAnimalFood();
        dryAnimalFood.setExpirationDate(new Date("07/07/2026"));
        dryAnimalFood.setPrice(100);
        dryAnimalFood.isExpired();
        dryAnimalFood.setStockAvailability(1);
        dryAnimalFood.isAvailable();
        dryAnimalFood.displayInfo();

        WetAnimalFood wetAnimalFood = new WetAnimalFood();
        wetAnimalFood.setExpirationDate(new Date("03/02/2020"));
        wetAnimalFood.setPrice(50);
        wetAnimalFood.isExpired();
        wetAnimalFood.setStockAvailability(9);
        wetAnimalFood.isAvailable();
        wetAnimalFood.displayInfo();

        TemporaryAdopter temporaryAdopter = new TemporaryAdopter();
        temporaryAdopter.setName("John");
        temporaryAdopter.setAvailableMoney(200);
        temporaryAdopter.adoptAnimal();
        temporaryAdopter.feedAnimal();
        temporaryAdopter.playWithAnimal();

        PermanentAdopter permanentAdopter = new PermanentAdopter();
        permanentAdopter.setName("Jack");
        permanentAdopter.setAvailableMoney(300);
        permanentAdopter.adoptAnimal();
        permanentAdopter.feedAnimal();
        permanentAdopter.playWithAnimal();

        InternVet internVet = new InternVet();
        internVet.setName("Mary");
        internVet.setSpecialization("canine");
        internVet.consultAnimal();

        SeniorVet seniorVet = new SeniorVet();
        seniorVet.setName("Anna");
        seniorVet.setSpecialization("feline");
        seniorVet.consultAnimal();

        IndoorRecreationalActivity indoorRecreationalActivity = new IndoorRecreationalActivity();
        indoorRecreationalActivity.setName("Indoor fetch");
        indoorRecreationalActivity.startActivity();

        OutdoorRecreationalActivity outdoorRecreationalActivity = new OutdoorRecreationalActivity();
        outdoorRecreationalActivity.setName("Obstacle course");
        outdoorRecreationalActivity.startActivity();


        System.out.println("Dog health level before going to intern (canine) vet : " + dog.getHealthLevel());
        dog.goToVet(internVet);
        System.out.println("Dog health level after going to intern (canine) vet : " + dog.getHealthLevel());
        System.out.println("Dog health level before going to senior (feline) vet : " + dog.getHealthLevel());
        dog.goToVet(seniorVet);
        System.out.println("Dog health level after going to senior (feline) vet : " + dog.getHealthLevel());
        System.out.println("Cat health level before going to intern (canine) vet : " + cat.getHealthLevel());
        cat.goToVet(internVet);
        System.out.println("Cat health level after going to intern (canine) vet : " + cat.getHealthLevel());
        System.out.println("Cat health level before going to senior (feline) vet : " + cat.getHealthLevel());
        cat.goToVet(seniorVet);
        System.out.println("Cat health level after going to senior (feline) vet : " + cat.getHealthLevel());
        System.out.println("Duck health level before going to intern vet : " + duck.getHealthLevel());
        duck.goToVet(internVet);
        System.out.println("Duck health level after going to intern vet : " + duck.getHealthLevel());
        System.out.println("Duck health level before going to senior vet : " + duck.getHealthLevel());
        duck.goToVet(seniorVet);
        System.out.println("Duck health level after going to senior vet : " + duck.getHealthLevel());

        System.out.println("Cat health level before eating wet food : " + cat.getHealthLevel());
        System.out.println("Cat hunger level before eating wet food : " + cat.getHungerLevel());
        cat.eat(wetAnimalFood);
        System.out.println("Cat health level after eating wet food : " + cat.getHealthLevel());
        System.out.println("Cat hunger level after eating wet food : " + cat.getHungerLevel());


        System.out.println("Cat health level before eating dry food : " + cat.getHealthLevel());
        System.out.println("Cat hunger level before eating dry food : " + cat.getHungerLevel());
        cat.eat(dryAnimalFood);
        System.out.println("Cat health level after eating dry food : " + cat.getHealthLevel());
        System.out.println("Cat hunger level after eating dry food : " + cat.getHungerLevel());


        System.out.println("Dog health level before eating wet food : " + dog.getHealthLevel());
        System.out.println("Dog hunger level before eating wet food : " + dog.getHungerLevel());
        dog.eat(dryAnimalFood);
        System.out.println("Dog health level after eating wet food : " + dog.getHealthLevel());
        System.out.println("Dog hunger level after eating wet food : " + dog.getHungerLevel());

        System.out.println("Dog health level before eating dry food : " + dog.getHealthLevel());
        System.out.println("Dog hunger level before eating dry food : " + dog.getHungerLevel());
        dog.eat(wetAnimalFood);
        System.out.println("Dog health level after eating dry food : " + dog.getHealthLevel());
        System.out.println("Dog hunger level after eating dry food : " + dog.getHungerLevel());


        System.out.println("Dry food stock availability : " + dryAnimalFood.getStockAvailability());
        System.out.println("Temporary adopter available money before feeding dry food : " + temporaryAdopter.getAvailableMoney());
        temporaryAdopter.feedAnimal(dryAnimalFood);
        System.out.println("Temporary adopter available money after feeding dry food : " + temporaryAdopter.getAvailableMoney());
        System.out.println("Dry food stock availability : " + dryAnimalFood.getStockAvailability());

        System.out.println("Wet food stock availability : " + wetAnimalFood.getStockAvailability());
        System.out.println("Temporary adopter available money before feeding wet food : " + temporaryAdopter.getAvailableMoney());
        temporaryAdopter.feedAnimal(wetAnimalFood);
        System.out.println("Temporary adopter available money after feeding wet food : " + temporaryAdopter.getAvailableMoney());
        System.out.println("Wet food stock availability : " + wetAnimalFood.getStockAvailability());


        System.out.println("Dry food stock availability : " + dryAnimalFood.getStockAvailability());
        System.out.println("Permanent adopter available money before feeding dry food : " + permanentAdopter.getAvailableMoney());
        permanentAdopter.feedAnimal(dryAnimalFood);
        System.out.println("Temporary adopter available money after feeding dry food : " + permanentAdopter.getAvailableMoney());
        System.out.println("Dry food stock availability : " + dryAnimalFood.getStockAvailability());

        System.out.println("Wet food stock availability : " + wetAnimalFood.getStockAvailability());
        System.out.println("Permanent adopter available money before feeding wet food : " + permanentAdopter.getAvailableMoney());
        permanentAdopter.feedAnimal(wetAnimalFood);
        System.out.println("Temporary adopter available money after feeding wet food : " + permanentAdopter.getAvailableMoney());
        System.out.println("Wet food stock availability : " + wetAnimalFood.getStockAvailability());
    }
}
package assignment;

import java.util.Date;
import java.util.concurrent.ScheduledThreadPoolExecutor;

public class App {
    public static void main(String[] args) {

        //Intr-o zi, o fetita mica de 7 ani, cu par roscat si iubitoare de animale,
        // a intrat impreuna cu tatal ei inalt intr-un adapost de animale,
        // pentru a adopta un animal.
        Adopter fetita = new PermanentAdopter();
        fetita.setName("Fetita");
        fetita.setAge(7);
        fetita.setHeight(1.2f);
        fetita.setHairColor("Red");
        fetita.setAvailableMoney(5000);

        //Fetita s-a indragostit de un catel, care era o corcitura de labrador.
        //Cainele, era foarte nefericit, slab si nu voia sa manance.
        Dog dog = new Dog();
        dog.setBreed("Labrador corcitura");
        dog.setAge(5);
        dog.setStateOfMindLevel(1);
        dog.setWeight(2);
        dog.setHungerLevel(0);
        dog.setHealthLevel(5);

        System.out.println("Dog hunger level : " + dog.getHungerLevel());
        System.out.println("Dog health level : " + dog.getHealthLevel());
        System.out.println("Dog state of mind level : " + dog.getStateOfMindLevel());
        System.out.println("Dog weight : " + dog.getWeight());

        //Fetita l-a adoptat si i-a pus un nume frumos.
        fetita.adoptAnimal(dog, "Lucky");

        //Cainele a fost foarte fricos la inceput, asa ca fetita il hranea
        //cu mancare pentru catei. Dupa catva timp, catelul, in varsta de cativa ani,
        // a inceput sa ia in greutate, si a inceput sa se simta mai energic.
        //Fetita a inceput sa se joace cu el, iar pe masura ce o facea tot mai mult,
        // catelul a inceput sa fie tot mai sanatos, sa arate tot mai bine.

        DogFood dogFood = new DogFood();
        dogFood.setName("DogFood");
        dogFood.setPrice(50);
        dogFood.setExpirationDate(new Date("10/10/2030"));
        dogFood.setQuantity(1000);
        dogFood.setStockAvailability(10);
        dogFood.setCalories(300);

        for(int i=0; i <= 15; i++)
        {
            fetita.feedAnimal(dogFood);
            dog.eat(dogFood);
            fetita.playWithAnimal(dog);
            dog.play();
        }

        System.out.println("Dog hunger level : " + dog.getHungerLevel());
        System.out.println("Dog health level : " + dog.getHealthLevel());
        System.out.println("Dog state of mind level : " + dog.getStateOfMindLevel());
        System.out.println("Dog weight : " + dog.getWeight());


        //Intr-o zi fetita l-a dus la veterniar, care i-a facut vaccinurile periodice
        // si deparazitare. Catelului i-a fost foarte frica de veterniar
        // si inainte ca acesta sa ii aplice tratamentul medical, dar dupa a primit tratamentul,
        // i-a fost si mai frica.

        Vet vet = new SeniorVet();
        vet.setName("Anna");
        vet.setSpecialization("canine");

        dog.decreaseStateOfMindLevel();

        dog.goToVet(vet);

        dog.decreaseStateOfMindLevel();

        System.out.println("Dog hunger level : " + dog.getHungerLevel());
        System.out.println("Dog health level : " + dog.getHealthLevel());
        System.out.println("Dog state of mind level : " + dog.getStateOfMindLevel());
        System.out.println("Dog weight : " + dog.getWeight());

        //Dupa ce fetita l-a hranit pe catel cu hrana umeda pentru ceva timp,
        //acesta s-a ingrasat asa ca a trebuit sa ii schimbe hrana cu un tip de hrana speciala
        // pentru catei, care era mai putin calorica.

        AnimalFood lowCalorieDogFood = new LowCalorieDogFood();
        lowCalorieDogFood.setName("LowCalorieDogFood");
        lowCalorieDogFood.setPrice(100);
        lowCalorieDogFood.setExpirationDate(new Date("10/10/2030"));
        lowCalorieDogFood.setQuantity(500);
        lowCalorieDogFood.setStockAvailability(9);
        lowCalorieDogFood.setCalories(150);

        //Pentru a-l face sa slabeasca, fetita avea rutina aceasta cu catelul, aproape zilnic:
        //
        //- Dupa trezire, ii dadea de mancare, cu acea mancare speciala si il scotea la plimbare.
        // Ajungeau acasa, catelul se culca, fetita facea teme.
        // Catelul se trezea, si fetita se juca cu mingea cu el in gradina.
        // Seara fetita il mai scotea inca o data pe catel afara la plimbare,
        // si pe urma catelul manca din nou si se culca.
        //
        //Cu rutina aceasta, fetita a reusit sa ii tina sub control nevoile si greutatea catelului.

        for(int i=0; i<=15; i++)
        {
            fetita.feedAnimal(lowCalorieDogFood);
            dog.eat(lowCalorieDogFood);

            dog.walk();
            fetita.goForAWalkWithAnimal();

            dog.sleep();

            fetita.playWithAnimal();
            dog.play();

            dog.walk();
            fetita.goForAWalkWithAnimal();

            fetita.feedAnimal(lowCalorieDogFood);
            dog.eat(lowCalorieDogFood);

            dog.sleep();
        }

        System.out.println("Dog hunger level : " + dog.getHungerLevel());
        System.out.println("Dog health level : " + dog.getHealthLevel());
        System.out.println("Dog state of mind level : " + dog.getStateOfMindLevel());
        System.out.println("Dog weight : " + dog.getWeight());
    }

}
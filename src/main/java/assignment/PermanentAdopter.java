package assignment;

public class PermanentAdopter extends Adopter{
    @Override
    public void adoptAnimal() {
        System.out.println("Permanent adopter adopts animal.");
    }

    @Override
    public void playWithAnimal() {
        System.out.println("Permanent adopter plays with animal.");
    }

    @Override
    public void feedAnimal() {
        System.out.println("Permanent adopter feeds animal.");
    }

    @Override
    public void goForAWalkWithAnimal() {
        System.out.println("Permanent adopter goes for a walk with animal.");
    }


}

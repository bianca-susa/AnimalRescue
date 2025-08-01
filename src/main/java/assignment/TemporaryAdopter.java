package assignment;

public class TemporaryAdopter extends Adopter{
    @Override
    public void adoptAnimal() {
        System.out.println("Temporary adopter adopts animal.");
    }

    @Override
    public void playWithAnimal() {
        System.out.println("Temporary adopter plays with animal.");
    }

    @Override
    public void feedAnimal() {
        System.out.println("Temporary adopter feeds animal.");
    }

    @Override
    public void goForAWalkWithAnimal() {
        System.out.println("Temporary adopter goes for a walk with animal.");
    }
}

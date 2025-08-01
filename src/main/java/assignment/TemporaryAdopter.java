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
}

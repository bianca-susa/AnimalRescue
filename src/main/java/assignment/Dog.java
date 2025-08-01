package assignment;

public class Dog extends Animal{
    @Override
    public void sleep() {
        System.out.println("Dog sleeps.");
    }

    @Override
    public void eat() {
        System.out.println("Dog eats.");
    }

    @Override
    public void play() {
        System.out.println("Dog plays.");
    }
}

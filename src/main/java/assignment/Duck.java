package assignment;

public class Duck extends Animal{
    @Override
    public void sleep() {
        System.out.println("Duck sleeps.");
    }

    @Override
    public void eat() {
        System.out.println("Duck eats.");
    }

    @Override
    public void play() {
        System.out.println("Duck plays.");
    }
}

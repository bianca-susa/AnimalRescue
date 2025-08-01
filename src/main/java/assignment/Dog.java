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

    @Override
    public void goToVet(Vet vet)
    {
        if(vet.getSpecialization().equals("canine"))
        {
            vet.consultAnimal();
            increaseHealthLevel();
        }
        else System.out.println("Vet cannot consult dog.");
    }

    public void walk()
    {
        increaseStateOfMindLevel();
        this.setWeight(this.getWeight() - 0.1f);
        System.out.println("Go to a walk outside.");
    }
}

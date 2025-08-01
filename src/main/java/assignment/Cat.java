package assignment;

public class Cat extends Animal{
    @Override
    public void sleep() {
        System.out.println("Cat sleeps.");
    }

    @Override
    public void eat() {
        System.out.println("Cat eats.");
    }

    @Override
    public void play() {
        System.out.println("Cat plays.");
    }

    @Override
    public void goToVet(Vet vet)
    {
        if(vet.getSpecialization().equals("feline"))
        {
            vet.consultAnimal();
            increaseHealthLevel();
        }
        else System.out.println("Vet cannot consult cat.");
    }
}

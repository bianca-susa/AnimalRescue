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

    @Override
    public void goToVet(Vet vet)
    {
        if(vet.getSpecialization().equals("other"))
        {
            vet.consultAnimal();
            increaseHealthLevel();
        }
        else System.out.println("Vet cannot consult duck.");
    }
}

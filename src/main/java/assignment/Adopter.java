package assignment;

public class Adopter {
    private String name;
    private int availableMoney;

    public Adopter(){

    }
    public Adopter(String name, int availableMoney) {
        this.name = name;
        this.availableMoney = availableMoney;
    }

    public void adoptAnimal()
    {
        System.out.println("Adopter adopts animal.");
    }

    public void playWithAnimal()
    {
        System.out.println("Adopter plays with animal.");
    }

    public void feedAnimal()
    {
        System.out.println("Adopter feeds animal.");
    }
    public String getName() {
        return name;
    }

    public void setName(String newName) {
        this.name = newName;
    }

    public int getAvailableMoney() {
        return availableMoney;
    }

    public void setAvailableMoney(int newAvailableMoney) {
        this.availableMoney = newAvailableMoney;
    }
}

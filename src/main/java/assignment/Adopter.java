package assignment;

public abstract class Adopter {
    private String name;
    private int availableMoney;

    public Adopter(){

    }
    public Adopter(String name, int availableMoney) {
        this.name = name;
        this.availableMoney = availableMoney;
    }

    public abstract void adoptAnimal();

    public abstract void playWithAnimal();

    public abstract void feedAnimal();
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

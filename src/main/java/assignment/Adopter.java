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

    public void feedAnimal(AnimalFood animalFood)
    {
        if(animalFood.getStockAvailability() > 0)
        {
            int newAvailableMoney = this.availableMoney - animalFood.getPrice();
            if(newAvailableMoney >= 0)
            {
                this.setAvailableMoney(newAvailableMoney);
                animalFood.setStockAvailability(animalFood.getStockAvailability() - 1);
            }
            else System.out.println("Cannot feed animal.");
        }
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

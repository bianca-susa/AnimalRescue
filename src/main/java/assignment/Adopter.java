package assignment;

public abstract class Adopter {
    private String name;
    public int age;
    public float height;
    public String hairColor;
    private int availableMoney;

    public Adopter(){

    }
    public Adopter(String name, int availableMoney) {
        this.name = name;
        this.availableMoney = availableMoney;
    }

    public abstract void adoptAnimal();

    public void adoptAnimal(Animal animal, String name)
    {
        animal.setName(name);
    }

    public abstract void playWithAnimal();

    public void playWithAnimal(Animal animal)
    {
        animal.increaseStateOfMindLevel();
        animal.increaseHealthLevel();
        animal.setWeight(animal.getWeight() - 0.1f);
    }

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

    public abstract void goForAWalkWithAnimal();
    public String getName() {
        return name;
    }

    public void setName(String newName) {
        this.name = newName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public float getHeight() {
        return height;
    }

    public void setHeight(float height) {
        this.height = height;
    }

    public String getHairColor() {
        return hairColor;
    }

    public void setHairColor(String hairColor) {
        this.hairColor = hairColor;
    }

    public int getAvailableMoney() {
        return availableMoney;
    }

    public void setAvailableMoney(int newAvailableMoney) {
        this.availableMoney = newAvailableMoney;
    }
}

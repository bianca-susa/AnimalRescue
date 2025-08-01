package assignment;

public abstract class Animal {
    private String name;
    private int age;
    private int weight;
    private int healthLevel;
    private int hungerLevel;
    private int stateOfMindLevel;
    private String favoriteFood;
    private String favoriteRecreationalActivity;

    public Animal()
    {

    }
    public Animal(String name, int age, int healthLevel, int hungerLevel, int stateOfMindLevel, String favoriteFood, String favoriteRecreationalActivity) {
        this.name = name;
        this.age = age;
        this.healthLevel = healthLevel;
        this.hungerLevel = hungerLevel;
        this.stateOfMindLevel = stateOfMindLevel;
        this.favoriteFood = favoriteFood;
        this.favoriteRecreationalActivity = favoriteRecreationalActivity;
    }

    public abstract void sleep();

    public abstract void eat();

    public abstract void play();

    public void decreaseHealthLevel()
    {
        if(this.healthLevel > 0)
            healthLevel--;
    }

    public void decreaseStateOfMindLevel()
    {
        if(this.stateOfMindLevel > 0)
            stateOfMindLevel--;
    }

    public void decreaseHungerLevel()
    {
        if(this.hungerLevel > 0)
            hungerLevel--;
    }

    public void increaseHealthLevel()
    {
        if(this.healthLevel < 10)
            healthLevel++;
    }

    public void increaseStateOfMindLevel()
    {
        if(this.stateOfMindLevel < 10)
            stateOfMindLevel++;
    }

    public void increaseHungerLevel()
    {
        if(this.hungerLevel < 10)
            hungerLevel++;
    }

    public void eat(AnimalFood animalFood)
    {
        if(animalFood.isExpired())
        {
            this.decreaseHealthLevel();
            this.decreaseStateOfMindLevel();
        }
        else
        {
            this.decreaseHungerLevel();
            this.increaseStateOfMindLevel();
        }
    }

    public abstract void goToVet(Vet vet);

    public String getName() {
        return name;
    }

    public void setName(String newName) {
        this.name = newName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int newAge) {
        this.age = newAge;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int newWeight) {
        this.weight = newWeight;
    }

    public int getHealthLevel() {
        return healthLevel;
    }

    public void setHealthLevel(int newHealthLevel) {
        this.healthLevel = newHealthLevel;
    }

    public int getHungerLevel() {
        return hungerLevel;
    }

    public void setHungerLevel(int newHungerLevel) {
        this.hungerLevel = newHungerLevel;
    }

    public int getStateOfMindLevel() {
        return stateOfMindLevel;
    }

    public void setStateOfMindLevel(int newStateOfMindLevel) {
        this.stateOfMindLevel = newStateOfMindLevel;
    }

    public String getFavoriteFood() {
        return favoriteFood;
    }

    public void setFavoriteFood(String newFavoriteFood) {
        this.favoriteFood = newFavoriteFood;
    }

    public String getFavoriteRecreationalActivity() {
        return favoriteRecreationalActivity;
    }

    public void setFavoriteRecreationalActivity(String newFavoriteRecreationalActivity) {
        this.favoriteRecreationalActivity = newFavoriteRecreationalActivity;
    }
}

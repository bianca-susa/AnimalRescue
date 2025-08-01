package assignment;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Date;

public abstract class AnimalFood {
    private String name;
    private int price;
    private int quantity;
    private int calories;
    private Date expirationDate;
    private int stockAvailability;

    public AnimalFood()
    {

    }
    public AnimalFood(String name, int price, int quantity, Date expirationDate, int stockAvailability) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.expirationDate = expirationDate;
        this.stockAvailability = stockAvailability;
    }

    public boolean isAvailable()
    {
        return stockAvailability > 0;
    }

    public boolean isExpired()
    {
        return this.expirationDate.toInstant().isBefore(Instant.now());
    }

    public abstract void displayInfo();

    public String getName() {
        return name;
    }

    public void setName(String newName) {
        this.name = newName;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int newPrice) {
        this.price = newPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int newQuantity) {
        this.quantity = newQuantity;
    }

    public int getCalories() {
        return calories;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }

    public Date getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(Date newExpirationDate) {
        this.expirationDate = newExpirationDate;
    }

    public int getStockAvailability() {
        return stockAvailability;
    }

    public void setStockAvailability(int newStockAvailability) {
        this.stockAvailability = newStockAvailability;
    }
}

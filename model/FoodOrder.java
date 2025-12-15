package model;

import java.io.Serializable;

public class FoodOrder implements Serializable {
    private FoodItem item;
    private int quantity;

    public FoodOrder(FoodItem item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    public double getCost() {
        return item.getPrice() * quantity;
    }

    public FoodItem getItem() {
        return item;
    }

    public int getQuantity() {
        return quantity;
    }
}

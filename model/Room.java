package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public abstract class Room implements Serializable {
    protected int roomNumber;
    protected List<Customer> customers = new ArrayList<>();
    protected List<FoodOrder> orders = new ArrayList<>();

    public Room(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public abstract double getRoomCharge();

    public void addFood(FoodOrder order) {
        orders.add(order);
    }

    public List<FoodOrder> getOrders() {
        return orders;
    }

    public int getRoomNumber() {
        return roomNumber;
    }
}

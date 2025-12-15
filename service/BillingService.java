package service;

import model.FoodOrder;
import model.Room;

public class BillingService {

    public static double generateBill(Room room) {
        double total = room.getRoomCharge();

        for (FoodOrder order : room.getOrders()) {
            total += order.getCost();
        }
        return total;
    }
}

import model.*;
import service.*;
import util.FileUtil;
import exception.RoomNotAvailableException;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HotelService hotel = FileUtil.load();

        try {
            Customer c1 = new Customer("Harsh", "9999999999", "M");
            Customer c2 = new Customer("Rahul", "8888888888", "M");

            hotel.bookDoubleRoom(101, c1, c2);

            hotel.orderFood(101, new FoodOrder(FoodItem.PASTA, 2));
            hotel.orderFood(101, new FoodOrder(FoodItem.COKE, 1));

            Room room = hotel.checkout(101);
            double bill = BillingService.generateBill(room);

            System.out.println("Total Bill: ₹" + bill);

        } catch (RoomNotAvailableException e) {
            System.out.println(e.getMessage());
        }

        Thread backup = new Thread(new FileUtil(hotel));
        backup.start();
    }
}

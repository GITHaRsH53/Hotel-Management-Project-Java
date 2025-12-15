package service;

import model.*;
import exception.RoomNotAvailableException;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class HotelService implements Serializable {

    private Map<Integer, Room> rooms = new HashMap<>();

    public void bookSingleRoom(int roomNo, Customer customer)
            throws RoomNotAvailableException {
        if (rooms.containsKey(roomNo))
            throw new RoomNotAvailableException("Room already booked");

        rooms.put(roomNo, new SingleRoom(roomNo, customer));
    }

    public void bookDoubleRoom(int roomNo, Customer c1, Customer c2)
            throws RoomNotAvailableException {
        if (rooms.containsKey(roomNo))
            throw new RoomNotAvailableException("Room already booked");

        rooms.put(roomNo, new DoubleRoom(roomNo, c1, c2));
    }

    public void orderFood(int roomNo, FoodOrder order) {
        Room room = rooms.get(roomNo);
        if (room != null) {
            room.addFood(order);
        }
    }

    public Room checkout(int roomNo) {
        return rooms.remove(roomNo);
    }

    public Room getRoom(int roomNo) {
        return rooms.get(roomNo);
    }
}

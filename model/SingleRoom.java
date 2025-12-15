package model;

public class SingleRoom extends Room {

    public SingleRoom(int roomNumber, Customer customer) {
        super(roomNumber);
        customers.add(customer);
    }

    @Override
    public double getRoomCharge() {
        return 2200;
    }
}

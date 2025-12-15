package model;

public class DoubleRoom extends Room {

    public DoubleRoom(int roomNumber, Customer c1, Customer c2) {
        super(roomNumber);
        customers.add(c1);
        customers.add(c2);
    }

    @Override
    public double getRoomCharge() {
        return 4000;
    }
}

package util;

import service.HotelService;

import java.io.*;

public class FileUtil implements Runnable {

    private HotelService hotel;

    public FileUtil(HotelService hotel) {
        this.hotel = hotel;
    }

    @Override
    public void run() {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream("backup.dat"))) {
            oos.writeObject(hotel);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static HotelService load() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream("backup.dat"))) {
            return (HotelService) ois.readObject();
        } catch (Exception e) {
            return new HotelService();
        }
    }
}

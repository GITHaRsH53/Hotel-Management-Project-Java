package model;

public enum FoodItem {
    SANDWICH(50),
    PASTA(60),
    NOODLES(70),
    COKE(30);

    private final int price;

    FoodItem(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }
}

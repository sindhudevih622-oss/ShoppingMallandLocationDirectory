package mallscape;

public class Location {

    private int floor;
    private String shopNumber;

    public Location(int floor, String shopNumber) {
        this.floor = floor;
        this.shopNumber = shopNumber;
    }

    public int getFloor() {
        return floor;
    }

    public String getShopNumber() {
        return shopNumber;
    }

    @Override
    public String toString() {
        return "Floor " + floor + ", Shop " + shopNumber;
    }
}
 package mallscape;

public class Store {

    private String name;
    private String category;
    private int floor;
    private String shopNumber;
    private String mallName;

    public Store(String name, String category, int floor,
                 String shopNumber, String mallName) {
        this.name = name;
        this.category = category;
        this.floor = floor;
        this.shopNumber = shopNumber;
        this.mallName = mallName;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getFloor() {
        return floor;
    }

    public String getShopNumber() {
        return shopNumber;
    }

    public String getMallName() {
        return mallName;
    }

    public String getLocation() {
        return "Floor " + floor + ", Shop " + shopNumber;
    }

    @Override
    public String toString() {
        return name + " - " + category + " - "
                + getLocation() + " - " + mallName;
    }
}
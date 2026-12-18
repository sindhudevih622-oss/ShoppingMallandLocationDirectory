  package mallscape;

public class Sales {

    private String storeName;
    private double amount;

    public Sales(String storeName, double amount) {
        this.storeName = storeName;
        this.amount = amount;
    }

    public String getStoreName() {
        return storeName;
    }

    public double getAmount() {
        return amount;
    }
}
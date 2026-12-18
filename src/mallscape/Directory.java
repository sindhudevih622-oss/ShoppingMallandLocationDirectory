package mallscape;

import java.util.ArrayList;
import java.util.List;

public class Directory {

    private SinglyLinkedList<Store> stores;
    private DoublyLinkedList<Mall> malls;

    public Directory() {
        stores = new SinglyLinkedList<>();
        malls = new DoublyLinkedList<>();

        loadSampleData();
    }

    private void loadSampleData() {
        malls.add(new Mall(
                "PVP Square",
                "Vijayawada",
                "A shopping destination with fashion, food and lifestyle stores."
        ));

        malls.add(new Mall(
                "LEPL Centro",
                "Vijayawada",
                "A mall directory for browsing fashion, food and everyday shopping."
        ));

        malls.add(new Mall(
                "CMR Central",
                "Visakhapatnam",
                "A shopping destination with a range of retail categories."
        ));

        addStore("Style Avenue", "Fashion", 1, "101", "PVP Square");
        addStore("Tech Corner", "Electronics", 1, "102", "PVP Square");
        addStore("Book Nest", "Books", 2, "201", "PVP Square");
        addStore("Sweet Treats", "Food", 2, "202", "PVP Square");
        addStore("Urban Steps", "Footwear", 3, "301", "PVP Square");
        addStore("Glow Studio", "Beauty", 3, "302", "PVP Square");

        addStore("Trend House", "Fashion", 1, "110", "LEPL Centro");
        addStore("Gadget Hub", "Electronics", 1, "111", "LEPL Centro");
        addStore("Daily Needs", "Grocery", 2, "210", "LEPL Centro");
        addStore("Cafe Bloom", "Food", 2, "211", "LEPL Centro");
        addStore("Step Up", "Footwear", 3, "310", "LEPL Centro");
        addStore("Beauty Point", "Beauty", 3, "311", "LEPL Centro");

        addStore("Fashion Lane", "Fashion", 1, "120", "CMR Central");
        addStore("Digital World", "Electronics", 1, "121", "CMR Central");
        addStore("Readers' Corner", "Books", 2, "220", "CMR Central");
        addStore("Food Street", "Food", 2, "221", "CMR Central");
        addStore("Walk Easy", "Footwear", 3, "320", "CMR Central");
        addStore("Care & Glow", "Beauty", 3, "321", "CMR Central");
    }

    private void addStore(String name, String category, int floor,
                          String shopNumber, String mallName) {
        stores.add(new Store(
                name, category, floor, shopNumber, mallName
        ));
    }

    public List<Store> getStores() {
        return stores.toList();
    }

    public List<Mall> getMalls() {
        return malls.toList();
    }

    public List<Store> searchStores(String query) {
        List<Store> results = new ArrayList<>();
        String term = query == null ? "" : query.trim().toLowerCase();

        for (Store store : stores.toList()) {
            if (store.getName().toLowerCase().contains(term)
                    || store.getCategory().toLowerCase().contains(term)
                    || store.getMallName().toLowerCase().contains(term)
                    || store.getShopNumber().toLowerCase().contains(term)
                    || String.valueOf(store.getFloor()).equals(term)) {
                results.add(store);
            }
        }

        return results;
    }

    public List<Store> getStoresForMall(String mallName) {
        List<Store> results = new ArrayList<>();

        for (Store store : stores.toList()) {
            if (store.getMallName().equals(mallName)) {
                results.add(store);
            }
        }

        return results;
    }

    public int getStoreCount() {
        return stores.size();
    }

    public int getMallCount() {
        return malls.size();
    }
}
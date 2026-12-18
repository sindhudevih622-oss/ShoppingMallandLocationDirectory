package mallscape;

public class Mall {

    private String name;
    private String city;
    private String description;

    public Mall(String name, String city, String description) {
        this.name = name;
        this.city = city;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return name + " - " + city;
    }
}
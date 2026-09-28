public class Property {

    String name;
    int price;
    int rent;
    Player owner;

    public Property(String name, int price, int rent) {
        this.name = name;
        this.price = price;
        this.rent = rent;
        owner = null;
    }
}
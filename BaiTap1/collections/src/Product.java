public class Product {
    String id, name;
    int price;

    public Product(String id, String name, int price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return "ID = " + id + " | Name = " + name + " | Price = " + price;
    }
}

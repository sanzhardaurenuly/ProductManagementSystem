public class Product {
    private static int idGenerator = 1;
    private int id;
    private String name;
    private double price;
    private String category;

    public Product() {
        this.id = idGenerator;
        idGenerator++;
    }

    public Product(String name, String category, double price) {
        this.id = idGenerator;
        idGenerator++;
        this.category = category;
        this.name = name;
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPrice(double price) {
        this.price = price;
    }


    @Override
    public String toString() {
        return "ID: " + id + ", " + "Name: " + name + ", " + "Category: " + category + ", " + "Price: " + price;

    }
}

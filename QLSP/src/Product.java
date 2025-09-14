package QLSP.src;

public class Product {
    private String id;
    private String name;
    private double price;
    private String description;
    private String category;
    private int quantity;
    private double discount; // Giảm giá (%)

    public Product(String id, String name, double price, String description, String category, int quantity, double discount) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
        this.category = category;
        this.quantity = quantity;
        this.discount = discount;
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getDiscount() { return discount; }
    public void setDiscount(double discount) { this.discount = discount; }

    // Tính giá sau giảm giá
    public double getDiscountedPrice() {
        return price * (1 - discount / 100);
    }

    @Override
    public String toString() {
        return "Ma: " + id + ", Ten: " + name + ", Gia: $" + price + 
               ", Mô ta: " + description + ", Danh muc: " + category + 
               ", So luong: " + quantity + ", Giam gia: " + discount + "%";
    }
}
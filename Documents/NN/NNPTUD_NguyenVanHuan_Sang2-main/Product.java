
public class Product {
// Các thuộc tính của Product
    private int id;
    private String name;
    private double price;
    private int quantity;
    private String category;
    private boolean isAvailable;

// Constructor function Product để tạo đối tượng sản phẩm
    public Product(int id, String name, double price, int quantity, String category, boolean isAvailable) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.category = category;
        this.isAvailable = isAvailable;
    }

// Getter và Setter methods
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

//Tính tổng giá trị kho hàng
    public double getTotalValue() {
        return this.price * this.quantity;
    }

//Tạo mảng mới chỉ chứa name, price của mỗi sản phẩm
    public String getNameAndPrice() {
        return "Tên: " + this.name + " - Giá: " + String.format("%,.0f", this.price) + " VNĐ";
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + String.format("%,.0f", price) +
                ", quantity=" + quantity +
                ", category='" + category + '\'' +
                ", isAvailable=" + isAvailable +
                '}';
    }

//Phương thức để hiển thị thông tin sản phẩm dạng HTML
    public String toHtmlRow() {
        return "<tr>" +
                "<td>" + id + "</td>" +
                "<td>" + name + "</td>" +
                "<td>" + String.format("%,.0f", price) + " VNĐ</td>" +
                "<td>" + quantity + "</td>" +
                "<td>" + category + "</td>" +
                "<td>" + (isAvailable ? "Có" : "Không") + "</td>" +
                "<td>" + String.format("%,.0f", getTotalValue()) + " VNĐ</td>" +
                "</tr>";
    }
}


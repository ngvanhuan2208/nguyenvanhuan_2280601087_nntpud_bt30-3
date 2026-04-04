import java.util.ArrayList;
import java.util.List;

public class ProductManager {
    private Product[] products;

//Câu 2
    public ProductManager() {
        products = new Product[]{
                new Product(1, "iPhone 15 Pro", 30000000, 15, "Electronics", true),
                new Product(2, "Samsung Galaxy S24", 25000000, 8, "Electronics", true),
                new Product(3, "MacBook Pro M3", 45000000, 5, "Electronics", false),
                new Product(4, "Áo thun nam", 250000, 50, "Accessories", true),
                new Product(5, "Giày thể thao Nike", 2500000, 0, "Accessories", true),
                new Product(6, "Tai nghe AirPods", 5000000, 20, "Accessories", true),
                new Product(7, "iPad Air", 18000000, 12, "Electronics", true),
                new Product(8, "Balo laptop", 800000, 3, "Accessories", false)
        };
    }

//Câu 3
    public List<String> getNameAndPriceList() {
        List<String> result = new ArrayList<>();
        for (Product product : products) {
            result.add(product.getNameAndPrice());
        }
        return result;
    }

//Câu 4
    public List<Product> getInStockProducts() {
        List<Product> result = new ArrayList<>();
        for (Product product : products) {
            if (product.getQuantity() > 0) {
                result.add(product);
            }
        }
        return result;
    }

//Câu 5
    public boolean hasExpensiveProduct() {
        for (Product product : products) {
            if (product.getPrice() > 30000000) {
                return true;
            }
        }
        return false;
    }

//Câu 6
    public boolean areAllAccessoriesAvailable() {
        for (Product product : products) {
            if (product.getCategory().equals("Accessories") && !product.isAvailable()) {
                return false;
            }
        }
        return true;
    }

//Câu 7
    public double getTotalInventoryValue() {
        double total = 0;
        for (Product product : products) {
            total += product.getTotalValue();
        }
        return total;
    }

//Câu 8
    public List<String> getProductDetails() {
        List<String> details = new ArrayList<>();
        for (Product product : products) {
            String status = product.isAvailable() ? "Đang bán" : "Ngừng bán";
            details.add(product.getName() + " - " + product.getCategory() + " - " + status);
        }
        return details;
    }

//Câu 9
    public List<String> getProductProperties() {
        List<String> properties = new ArrayList<>();
        if (products.length > 0) {
            Product firstProduct = products[0];
            properties.add("Thuộc tính của sản phẩm đầu tiên:");
            properties.add("id: " + firstProduct.getId());
            properties.add("name: " + firstProduct.getName());
            properties.add("price: " + String.format("%,.0f", firstProduct.getPrice()));
            properties.add("quantity: " + firstProduct.getQuantity());
            properties.add("category: " + firstProduct.getCategory());
            properties.add("isAvailable: " + firstProduct.isAvailable());
        }
        return properties;
    }

//Câu 10
    public List<String> getAvailableAndInStockProductNames() {
        List<String> names = new ArrayList<>();
        for (Product product : products) {
            if (product.isAvailable() && product.getQuantity() > 0) {
                names.add(product.getName());
            }
        }
        return names;
    }

// Getter cho products
    public Product[] getProducts() {
        return products;
    }
}


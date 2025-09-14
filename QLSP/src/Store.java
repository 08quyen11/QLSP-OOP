package QLSP.src;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Store {
    private List<Product> products;

    public Store() {
        products = new ArrayList<>();
    }

    // Thêm sản phẩm
    public void addProduct(Product product) {
        products.add(product);
    }

    // Cập nhật sản phẩm theo ID
    public boolean updateProduct(String id, String name, double price, String description, String category, int quantity, double discount) {
        for (Product p : products) {
            if (p.getId().equals(id)) {
                p.setName(name);
                p.setPrice(price);
                p.setDescription(description);
                p.setCategory(category);
                p.setQuantity(quantity);
                p.setDiscount(discount);
                return true;
            }
        }
        return false;
    }

    // Áp dụng giảm giá cho sản phẩm
    public boolean applyDiscount(String id, double discount) {
        for (Product p : products) {
            if (p.getId().equals(id)) {
                if (discount >= 0 && discount <= 100) {
                    p.setDiscount(discount);
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    // Tính tổng giá trị hàng tồn kho theo danh mục
    public void calculateInventoryValueByCategory() {
        if (products.isEmpty()) {
            System.out.println("Khong co san pham nao.");
            return;
        }
        System.out.println("\n--- Gia tri hang ton kho theo danh muc ---");
        products.stream()
                .collect(Collectors.groupingBy(Product::getCategory))
                .forEach((category, productList) -> {
                    double totalValue = productList.stream()
                            .mapToDouble(p -> p.getPrice() * p.getQuantity())
                            .sum();
                    System.out.printf("Danh muc: %s, Tong gia tri: $%.2f%n", category, totalValue);
                });
    }

    // Đặt hàng
    public double placeOrder(String id, int orderQuantity) {
        for (Product p : products) {
            if (p.getId().equals(id)) {
                if (orderQuantity <= p.getQuantity() && orderQuantity > 0) {
                    p.setQuantity(p.getQuantity() - orderQuantity);
                    return orderQuantity * p.getDiscountedPrice();
                }
                return -1; // Số lượng không đủ hoặc không hợp lệ
            }
        }
        return -2; // Không tìm thấy sản phẩm
    }

    // Hiển thị tất cả sản phẩm
    public void displayAllProducts() {
        if (products.isEmpty()) {
            System.out.println("Khong co san pham nao.");
            return;
        }
        System.out.println("\n--- Danh sach tat ca san pham ---");
        for (Product p : products) {
            System.out.println(p);
        }
    }

    // Hiển thị sản phẩm theo giá (tăng dần)
    public void displayProductsByPrice() {
        if (products.isEmpty()) {
            System.out.println("Khong co san pham nao.");
            return;
        }
        System.out.println("\n--- San pham sap xep theo gia ---");
        List<Product> sortedProducts = products.stream()
                .sorted(Comparator.comparingDouble(Product::getPrice))
                .collect(Collectors.toList());
        for (Product p : sortedProducts) {
            System.out.println(p);
        }
    }

    // Hiển thị sản phẩm theo danh mục
    public void displayProductsByCategory(String category) {
        if (products.isEmpty()) {
            System.out.println("Khong co san pham nao.");
            return;
        }
        System.out.println("\n--- San pham theo danh muc: " + category + " ---");
        List<Product> filteredProducts = products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
        if (filteredProducts.isEmpty()) {
            System.out.println("Khong tim thay san pham trong danh muc: " + category);
        } else {
            for (Product p : filteredProducts) {
                System.out.println(p);
            }
        }
    }
}
package QLSP.src;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Store store = new Store();
        Scanner scanner = new Scanner(System.in);

        // Thêm một số sản phẩm mẫu
        store.addProduct(new Product("P01", "Laptop", 999.99, "May tinh doi moi", "Đien tu", 10, 0));
        store.addProduct(new Product("P02", "Ao thun", 19.99, "Ao thun cotton", "Quan ao", 50, 10));
        store.addProduct(new Product("P03", "Dien thoai", 699.99, "Dien thoai đoi moi", "Đien tu", 20, 5));
        store.addProduct(new Product("P04", "Quan jeans", 49.99, "Quan jeans xanh", "Quan ao", 30, 0));

        while (true) {
            System.out.println("\n=== Quan ly san pham cua hang ===");
            System.out.println("1. Them san pham");
            System.out.println("2. Cap nhat san pham");
            System.out.println("3. Hien thi san pham");
            System.out.println("4. Hien thi san pham theo gia");
            System.out.println("5. Hien thi san pham theo danh muc");
            System.out.println("6. Tinh tong gia tri ton kho theo danh muc");
            System.out.println("7. Ap dung giam gia cho san pham");
            System.out.println("8. Dat hang");
            System.out.println("9. Thoat");
            System.out.print("Nhap lua chon (1-9): ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Lua chon khong hop le.Vui long nhap từ 1-9:");
                continue;
            }

            switch (choice) {
                case 1: // Thêm sản phẩm
                    System.out.print("Nhap ma san pham: ");
                    String id = scanner.nextLine();
                    System.out.print("Nhap ten san pham: ");
                    String name = scanner.nextLine();
                    System.out.print("Nhap gia san pham: ");
                    double price;
                    try {
                        price = Double.parseDouble(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Gia khong hop le.SP chua duoc them");
                        break;
                    }
                    System.out.print("Nhap mo ta san pham: ");
                    String description = scanner.nextLine();
                    System.out.print("Nhap danh muc san pham: ");
                    String category = scanner.nextLine();
                    System.out.print("Nhap sl san pham: ");
                    int quantity;
                    try {
                        quantity = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("SL khong hop le.SP chua duoc them");
                        break;
                    }
                    System.out.print("Nhap phan tram giam gia (0-100): ");
                    double discount;
                    try {
                        discount = Double.parseDouble(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Giam gia khong hop le.SP chua duoc them");
                        break;
                    }
                    store.addProduct(new Product(id, name, price, description, category, quantity, discount));
                    System.out.println("San pham duoc them thanh cong!");
                    break;

                case 2: // Cập nhật sản phẩm
                    System.out.print("Nhap ma sp can cap nhat: ");
                    String updateId = scanner.nextLine();
                    System.out.print("Nhap ten san pham moi: ");
                    String newName = scanner.nextLine();
                    System.out.print("Nhap gia san pham moi: ");
                    double newPrice;
                    try {
                        newPrice = Double.parseDouble(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Gia khong hop le.SP chua duoc cap nhat");
                        break;
                    }
                    System.out.print("Nhap mo ta san pham moi: ");
                    String newDescription = scanner.nextLine();
                    System.out.print("Nhap danh muc san pham moi: ");
                    String newCategory = scanner.nextLine();
                    System.out.print("Nhap sl ton kho moi: ");
                    int newQuantity;
                    try {
                        newQuantity = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("SL khong hop le.SP chua duoc cap nhat");
                        break;
                    }
                    System.out.print("NhNhap phan tram giam gia moi (0-100): ");
                    double newDiscount;
                    try {
                        newDiscount = Double.parseDouble(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Giam gia khong hop le.SP chua duoc cap nhat");
                        break;
                    }
                    if (store.updateProduct(updateId, newName, newPrice, newDescription, newCategory, newQuantity, newDiscount)) {
                        System.out.println("SP cap nhat thanh cong!");
                    } else {
                        System.out.println("Khong tim thay san pham.");
                    }
                    break;

                case 3: // Hiển thị tất cả sản phẩm
                    store.displayAllProducts();
                    break;

                case 4: // Hiển thị sản phẩm theo giá
                    store.displayProductsByPrice();
                    break;

                case 5: // Hiển thị sản phẩm theo danh mục
                    System.out.print("NhNhap danh muc: ");
                    String categoryFilter = scanner.nextLine();
                    store.displayProductsByCategory(categoryFilter);
                    break;

                case 6: // Tính tổng giá trị hàng tồn kho theo danh mục
                    store.calculateInventoryValueByCategory();
                    break;

                case 7: // Áp dụng giảm giá
                    System.out.print("Nhap ma sp giam gia: ");
                    String discountId = scanner.nextLine();
                    System.out.print("Nhap phan tram giam gia (0-100): ");
                    double discountValue;
                    try {
                        discountValue = Double.parseDouble(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Giam gia khong hop le.");
                        break;
                    }
                    if (store.applyDiscount(discountId, discountValue)) {
                        System.out.println("Ap dung giam gia thanh cong!");
                    } else {
                        System.out.println("Khong tim thay sp hoac giam gia hop le.");
                    }
                    break;

                case 8: // Đặt hàng
                    System.out.print("Nhap ma san pham can dat: ");
                    String orderId = scanner.nextLine();
                    System.out.print("Nhap sl can dat: ");
                    int orderQuantity;
                    try {
                        orderQuantity = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("SL khong hop le.");
                        break;
                    }
                    double total = store.placeOrder(orderId, orderQuantity);
                    if (total == -1) {
                        System.out.println("So luong khong du hoac khong hop le.");
                    } else if (total == -2) {
                        System.out.println("Khong tim thay san pham.");
                    } else {
                        System.out.printf("Dat hang thanh cong!Tong tien: $%.2f%n", total);
                    }
                    break;

                case 9: // Thoát
                    System.out.println("Thoat chuong trinh.");
                    scanner.close();
                    return;

                default:
                    System.out.println("Lua chon khong hop le!Hay nhap lai:");
            }
        }
    }
}
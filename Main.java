package management;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final ProductManager manager = new ProductManager();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.setProperty("file.encoding", "UTF-8");

        while (true) {
            System.out.println("\n********************PRODUCT MANAGEMENT****************");
            System.out.println("1. Danh sách sản phẩm");
            System.out.println("2. Thêm mới sản phẩm");
            System.out.println("3. Cập nhật sản phẩm");
            System.out.println("4. Xóa sản phẩm");
            System.out.println("5. Tìm kiếm sản phẩm theo tên sản phẩm");
            System.out.println("6. Sắp xếp sản phẩm theo giá tăng dần");
            System.out.println("7. Thống kê số lượng sản phẩm theo danh mục");
            System.out.println("8. Thoát chương trình");
            System.out.print("Mời bạn đưa ra lựa chọn (1-8): ");

            int choice = readIntInput();

            switch (choice) {
                case 1:
                    showAll();
                    break;
                case 2:
                    inputNewProduct();
                    break;
                case 3:
                    modifyProduct();
                    break;
                case 4:
                    removeProduct();
                    break;
                case 5:
                    searchByName();
                    break;
                case 6:
                    sortByPrice();
                    break;
                case 7:
                    manager.displayCatalogStatistics();
                    break;
                case 8:
                    System.out.println("Hẹn gặp lại bạn lần sau!");
                    System.exit(0);
                default:
                    System.out.println("Vui lòng nhập số hợp lệ từ thanh menu (1 -> 8).");
            }
        }
    }

    private static void showAll() {
        System.out.println("\n--- DANH SÁCH TOÀN BỘ SẢN PHẨM ---");
        List<Product> list = manager.getAllProducts();
        if (list.isEmpty()) {
            System.out.println("Hệ thống kho hàng hiện tại đang trống.");
        } else {
            list.forEach(System.out::println);
        }
    }

    private static void inputNewProduct() {
        System.out.println("\n--- THÊM MỚI SẢN PHẨM ---");
        String name = readStringInput("Nhập tên sản phẩm (Không trùng lặp): ");

        System.out.print("Nhập giá bán (Phải lớn hơn 0): ");
        double price = readPriceInput();

        String title = readStringInput("Nhập tiêu đề sản phẩm: ");
        String catalog = readStringInput("Nhập danh mục phân loại: ");
        String status = readStatusInput();

        Date createdDate = new Date(System.currentTimeMillis());

        Product p = new Product(name, price, title, createdDate, catalog, status);
        manager.addProduct(p);
    }

    private static void modifyProduct() {
        System.out.println("\n--- CẬP NHẬT THÔNG TIN SẢN PHẨM ---");
        System.out.print("Nhập mã ID sản phẩm cần thay đổi: ");
        int id = readIntInput();

        if (!manager.checkProductExists(id)) {
            System.out.println("Lỗi: Mã ID sản phẩm không tồn tại trên hệ thống!");
            return;
        }

        String name = readStringInput("Nhập tên sản phẩm mới: ");
        System.out.print("Nhập giá bán mới (>0): ");
        double price = readPriceInput();
        String title = readStringInput("Nhập tiêu đề mới: ");
        String catalog = readStringInput("Nhập danh mục mới: ");
        String status = readStatusInput();

        Date createdDate = new Date(System.currentTimeMillis());

        Product p = new Product(id, name, price, title, createdDate, catalog, status);
        manager.updateProduct(p);
    }

    private static void removeProduct() {
        System.out.println("\n--- XÓA SẢN PHẨM ---");
        System.out.print("Nhập ID sản phẩm cần xóa: ");
        int id = readIntInput();

        if (!manager.checkProductExists(id)) {
            System.out.println("Lỗi: Không thể xóa vì không tìm thấy sản phẩm có ID = " + id);
            return;
        }

        System.out.print("Bạn có chắc chắn muốn xóa vĩnh viễn không? (Y/N): ");
        String confirm = scanner.nextLine().trim();
        if (confirm.equalsIgnoreCase("Y")) {
            manager.deleteProduct(id);
        } else {
            System.out.println("Đã huỷ lệnh xóa sản phẩm.");
        }
    }

    private static void searchByName() {
        System.out.println("\n--- TÌM KIẾM SẢN PHẨM THEO TÊN ---");
        String name = readStringInput("Nhập từ khóa tên sản phẩm: ");
        List<Product> list = manager.searchProductByName(name);
        if (list.isEmpty()) {
            System.out.println("Không tìm thấy sản phẩm nào khớp với từ khóa tìm kiếm.");
        } else {
            list.forEach(System.out::println);
        }
    }

    private static void sortByPrice() {
        System.out.println("\n--- DANH SÁCH SẢN PHẨM SẮP XẾP GIÁ TĂNG DẦN ---");
        List<Product> list = manager.getProductsSortedByPrice();
        if (list.isEmpty()) {
            System.out.println("Không có dữ liệu để sắp xếp.");
        } else {
            list.forEach(System.out::println);
        }
    }

    private static String readStringInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String res = scanner.nextLine().trim();
            if (res.isEmpty()) {
                System.out.println("Lỗi: Thông tin này bắt buộc nhập, không được để trống!");
            } else {
                return res;
            }
        }
    }

    private static int readIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Sai định dạng số nguyên. Mời nhập lại: ");
            }
        }
    }

    private static double readPriceInput() {
        while (true) {
            try {
                double val = Double.parseDouble(scanner.nextLine().trim());
                if (val <= 0) {
                    System.out.print("Ràng buộc lỗi: Giá sản phẩm phải lớn hơn 0. Hãy nhập lại: ");
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                System.out.print("Sai kiểu số thực. Mời nhập lại giá sản phẩm: ");
            }
        }
    }

    private static String readStatusInput() {
        while (true) {
            System.out.print("Nhập trạng thái sản phẩm (1: Hoạt động / 0: Ẩn): ");
            String status = scanner.nextLine().trim();
            if ("1".equals(status) || "0".equals(status)) {
                return status;
            }
            System.out.println("Trạng thái chỉ chấp nhận giá trị '1' hoặc '0'.");
        }
    }
}
import exception.InvalidProductException;
import model.Product;
import service.ProductService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductService service = new ProductService();

        while (true) {

            System.out.println("========= PRODUCT MANAGEMENT SYSTEM =========\n" +
                    "1. Thêm sản phẩm mới\n" +
                    "2. Hiển thị danh sách sản phẩm\n" +
                    "3. Cập nhật số lượng theo ID\n" +
                    "4. Xóa sản phẩm đã hết hàng\n" +
                    "5. Thoát chương trình\n" +
                    "=============================================");
            System.out.print("Lựa chọn của bạn: ");

            int choice = sc.nextInt();

            try {

                switch (choice) {

                    case 1:
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Quantity: ");
                        int qty = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Category: ");
                        String category = sc.nextLine();

                        service.addProduct(new Product(id, name, price, qty, category));
                        System.out.println("Thêm thành công!");
                        break;

                    case 2:
                        service.displayProducts();
                        break;

                    case 3:
                        System.out.print("Nhập ID: ");
                        int updateId = sc.nextInt();

                        System.out.print("Số lượng mới: ");
                        int newQty = sc.nextInt();

                        service.updateQuantity(updateId, newQty);
                        System.out.println("Cập nhật thành công!");
                        break;

                    case 4:
                        service.deleteOutOfStock();
                        System.out.println("Đã xóa sản phẩm hết hàng!");
                        break;

                    case 5:
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Lựa chọn không hợp lệ!");
                        break;
                }


            } catch (InvalidProductException e) {
                System.out.println("Lỗi: " + e.getMessage());
            }

        }

    }
}

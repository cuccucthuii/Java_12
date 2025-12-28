package HomeWork.Practice01;

import java.util.Scanner;

public class ProductBusiness {
    public static Product[] products = new Product[100];
    public static int currentIndex = 0;

    public void createProduct(Scanner scanner) {
        System.out.println("Nhập thông tin sản phẩm...");
        while (true) {
            Product p = new Product();
            p.inputData(scanner);

            if (isDuplicateName(p.getProductName())) {
                System.out.println("Sản phẩm đã tồn tại. Hãy thử lại!");
                continue;
            }

            products[currentIndex] = p;
            currentIndex++;
            System.out.println("Thêm sản phẩm thành công!");
            break;
        }
    }

    public void displayProduct() {
        if (currentIndex == 0) {
            System.out.println("Chưa có dữ liệu!");
            return;
        }
        System.out.println("Đang tải danh sách sản phẩm...");
        for (int i = 0; i < currentIndex; i++) {
            System.out.println(products[i].toString());
        }
    }

    public void updateProduct(Scanner scanner) {
        if (currentIndex == 0) {
            System.out.println("Chưa có dữ liệu");
            return;
        }

        System.out.println("Nhập vào id: ");
        int id = Integer.parseInt(scanner.nextLine());

        int indexUpdate = findById(id);

        if (indexUpdate == -1) {
            System.out.println("Không tìm thấy sản phẩm với id = " + id);
            return;
        }
        do {
            System.out.println("Lựa chọn cập nhật thông tin...");
            System.out.println("1. Tên");
            System.out.println("2. Giá");
            System.out.println("3. Danh mục");
            System.out.println("4. Số lượng");
            System.out.println("5. Huỷ");
            System.out.println("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("Nhập tên mới: ");
                    products[indexUpdate].inputProductName(scanner);
                    break;
                case 2:
                    System.out.println("Nhâp giá mới: ");
                    products[indexUpdate].inputProductPrice(scanner);
                    break;
                case 3:
                    System.out.println("Nhập danh mục mới: ");
                    products[indexUpdate].inputProductCategory(scanner);
                    break;
                case 4:
                    System.out.println("Nhập vào số lượng mới: ");
                    products[indexUpdate].inputProductQuantity(scanner);
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Lựa chọn từ 1 - 5");
            }
        } while (true);
    }

    public void deleteProduct(Scanner scanner) {
        if (currentIndex == 0) {
            System.out.println("Không có sản phẩm tồn tại trong kho!");
            return;
        }

        System.out.println("Nhập vào id: ");
        int id = Integer.parseInt(scanner.nextLine());

        int indexDelete = findById(id);
        if (indexDelete == -1) {
            System.out.println("Không tìm thấy sản phẩm với id " + id);
            return;
        }

        for (int i = currentIndex; i < currentIndex - 1; i++) {
            products[i] = products[i + 1];
        }
        currentIndex--;
    }

    public void seachProductByName(Scanner scanner) {
        if (currentIndex == 0) {
            System.out.println("Chưa có giữ liệu!");
            return;
        }

        System.out.println("Nhập vào tên sản phẩm: ");
        String name = scanner.nextLine();
        for (int i = 0; i < currentIndex; i++) {
            if (products[i].getProductName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println(products[i].toString());
            }
        }
    }

    public void arrangePriceProductASC(){
        if (currentIndex == 0) {
            System.out.println("Không có dữ liệu");
            return;
        }
        for (int i = 0; i < currentIndex - 1; i++) {
            for (int j = 0; j < currentIndex - 1 - i; j++) {
                if (products[j].getProductPrice() > products[j + 1].getProductPrice()) {
                    Product temp = products[j];
                    products[j] = products[j + 1];
                    products[j + 1] = temp;
                }
            }
        }
    }

    public void arrangePriceProductDESC(){
        if (currentIndex == 0) {
            System.out.println("Không có dữ liệu");
            return;
        }
        for (int i = 0; i < currentIndex - 1; i++) {
            for (int j = 0; j < currentIndex - 1 - i; j++) {
                if (products[j].getProductPrice() < products[j + 1].getProductPrice()) {
                    Product temp = products[j];
                    products[j] = products[j + 1];
                    products[j + 1] = temp;
                }
            }
        }
    }

    public static boolean isDuplicateName(String name) {
        for (int i = 0; i < currentIndex; i++) {
            if (products[i].getProductName().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    public static int findById(int id) {
        for (int i = 0; i < currentIndex; i++) {
            if (products[i].getProductId() == id) {
                return i;
            }
        }
        return -1;
    }

}

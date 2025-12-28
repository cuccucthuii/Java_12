package HomeWork.Practice01;

import java.util.Scanner;

public class Product {
    private static int counter = 1;
    private int productId;
    private String productName;
    private float productPrice;
    private String productCategory;
    private int productQuantity;

    public Product() {
        this.productId = counter++;
    }

    public Product(String productName, float productPrice, String productCategory, int productQuantity) {
        this.productId = counter++;
        this.productName = productName;
        this.productPrice = productPrice;
        this.productCategory = productCategory;
        this.productQuantity = productQuantity;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public float getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(float productPrice) {
        this.productPrice = productPrice;
    }

    public String getProductCategory() {
        return productCategory;
    }

    public void setProductCategory(String productCategory) {
        this.productCategory = productCategory;
    }

    public int getProductQuantity() {
        return productQuantity;
    }

    public void setProductQuantity(int productQuantity) {
        this.productQuantity = productQuantity;
    }

    //Các thuộc tính:
    //Mã sản phẩm (productId): Số nguyên tự tăng
    //Tên sản phẩm (productName): là một chuỗi có từ 10-50 ký tự, không trùng lặp
    //Giá sản phẩm (price): là số thực float có giá trị lớn hơn 0
    //Loại sản phẩm (category): là một chuỗi cố độ dài tối đa 200 ký tự
    //Số lượng tồn kho (quantity): là số nguyên có giá trị lớn hơn hoặc bằng 0
    //Gồm 2 constructor: không tham số và đầy đủ các tham số
    //Các phương thức getter/setter
    //Phương thức inputData(Scanner scanner): cho phép nhập đầy đủ thông tin của sản phẩm
    public void inputData(Scanner scanner) {
        inputProductName(scanner);
        inputProductPrice(scanner);
        inputProductCategory(scanner);
        inputProductQuantity(scanner);
    }

    public void inputProductName(Scanner scanner) {
        String regex = "^.{10,50}$";
        System.out.println("Nhập vào tên sản phẩm: ");
        do {
            String name = scanner.nextLine();
            if (!name.matches(regex)) {
                System.out.println("Vui lòng nhập tên sản phẩm từ 10 - 50 ký tự!");
            } else {
                this.productName = name;
                break;
            }
        } while (true);
    }

    public void inputProductPrice(Scanner scanner) {
        System.out.println("Nhập vào giá sản phẩm: ");
        do {
            if (scanner.hasNextFloat()){
                float price = Float.parseFloat(scanner.nextLine());

                if (price < 0) {
                    System.out.println("Số tiền phải lớn hơn 0!");
                } else {
                    this.productPrice = price;
                    break;
                }
            }else {
                System.out.println("Giá phải là số nguyên!");
                scanner.nextLine();
            }
        } while (true);
    }

    public void inputProductCategory(Scanner scanner) {
        System.out.println("Nhập vào danh mục: ");
        do {
            String category = scanner.nextLine();
            if (category.length() > 200) {
                System.out.println("Tên danh mục không được vượt quá 200 ký tự!");
            } else {
                this.productCategory = category;
                break;
            }
        } while (true);
    }

    public void inputProductQuantity(Scanner scanner) {
        System.out.println("Nhập vào số lượng hàng: ");
        do {
            int quantity = Integer.parseInt(scanner.nextLine());
            if (quantity < 0) {
                System.out.println("Số lượng hàng phải > 0!");
            } else {
                this.productQuantity = quantity;
                break;
            }
        } while (true);
    }

    //Ghi đè phương thức toString() để trả ra thông tin của đối tượng sản phẩm
    @Override
    public String toString() {
        return "ID: " + productId + " - Name: " + productName + " - Price: " + productPrice + " - Category: " + productCategory + " - Quantity: " + productQuantity;
    }
}

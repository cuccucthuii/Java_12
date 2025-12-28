package HomeWork.Practice03;

import java.util.Scanner;

public class Order {
    public static int count = 1;
    private int orderId;
    private String customerName;
    private int phoneNumber;
    private String address;
    private float orderAmount;
    private Status orderStatus;

    public Order() {
        this.orderId = count++;
    }

    public Order(String customerName, int phoneNumber, String address, float orderAmount, Status orderStatus) {
        this.orderId = count++;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.orderAmount = orderAmount;
        this.orderStatus = orderStatus;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public float getOrderAmount() {
        return orderAmount;
    }

    public void setOrderAmount(float orderAmount) {
        this.orderAmount = orderAmount;
    }

    public Status getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(Status orderStatus) {
        this.orderStatus = orderStatus;
    }

    //Các thuộc tính:
    //Mã đơn hàng (orderId): số nguyên tự tăng
    //Tên khách hàng (customerName): chuỗi gồm từ 6-100 ký tự
    //Số điện thoại (phoneNumber): chuỗi bắt buộc nhập có định dạng số điện thoại di động việt nam
    //Địa chỉ giao hàng (address): chuỗi bắt buộc nhập
    //Giá trị đơn hàng (orderAmount): số thực float có giá trị lớn hơn 0
    //Trạng thái đơn hàng (status): gồm các trạng thái Pending, Shipped, Delivered
    //Phương thức inputData(Scanner scanner): cho phép nhập đầy đủ thông tin đơn hàng
    public void inputData(Scanner scanner) {
        nameInput(scanner);
        phoneNumberInput(scanner);
        addressInput(scanner);
        orderAmountInput(scanner);
        orderStatusInput(scanner);
    }

    public void inputDataCreate(Scanner scanner) {
        nameInput(scanner);
        phoneNumberInput(scanner);
        addressInput(scanner);
        orderAmountInput(scanner);
    }

    public void nameInput(Scanner scanner) {
        System.out.println("Nhập vào tên khách hàng: ");
        while (true){
            String name = scanner.nextLine();
            if (name.length() < 6 || name.length() > 100) {
                System.err.println("Độ dài của tên không hợp lệ");
                continue;
            }else{
                this.customerName = name;
                break;
            }
        }
    }

    public void phoneNumberInput(Scanner scanner) {
        String regex = "^[0-9]{10}$";
        System.out.println("Nhập vào số điện thoại: ");
        while (true){
            String phonenumber = scanner.nextLine();
            if (phonenumber.matches(regex)){
                this.phoneNumber = Integer.parseInt(phonenumber);
                break;
            }else{
                System.out.println("Số điện thoại chưa đúng!");
            }
        }

    }

    public void addressInput(Scanner scanner) {
        System.out.println("Nhập vào địa chỉ: ");
        while (true){
            String address = scanner.nextLine();
            if (address.isEmpty() || address == null){
                System.out.println("Địa chỉ không hợp lệ!");
                continue;
            }else{
                this.address = address;
                break;
            }
        }
    }

    public void orderAmountInput(Scanner scanner) {
        String regex = "^[-+]?\\d*\\.?\\d+$";
        System.out.println("Nhập vào tổng tiền: ");
        while (true){
            String orderAmount = scanner.nextLine();
            if (orderAmount.matches(regex)){
                this.orderAmount = Float.parseFloat(orderAmount);
                break;
            }else{
                System.out.println("Giá trị không đúng định dạng!");
                continue;
            }
        }
    }

    public void orderStatusInput(Scanner scanner) {
        System.out.println("Nhập vào trạng thái đơn hàng: ");
        while (true){
            String orderStatus = scanner.nextLine();
            if (orderStatus.equalsIgnoreCase("Pending")){
                this.orderStatus = Status.Pending; // chờ xác nhận
                break;
            }else if (orderStatus.equalsIgnoreCase("Shipped")){
                this.orderStatus = Status.Shipped; // đã giao hàng cho đvi vận chuyển
                break;
            }else if(orderStatus.equalsIgnoreCase("Delivered")){
                this.orderStatus = Status.Delivered; // Đã giao hàng thành công
                break;
            } else{
                System.out.println("Vui lòng nhập đúng định dạng!");
                System.out.println("1. Pending");
                System.out.println("2. Shipped");
                System.out.println("3. Delivered");
            }
        }
    }

    //Ghi đè phương thức toString() để trả ra thông tin của đối tượng đơn hàng
    @Override
    public String toString() {
        return "ID: "+orderId+" - Customer Name: "+customerName+" - Phone Number: "+phoneNumber+" - Address: "+address+" - Total Amount: "+orderAmount+" - Order Status: "+orderStatus;
    }


}

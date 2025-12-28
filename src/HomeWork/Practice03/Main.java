package HomeWork.Practice03;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        OrderBusiness mm = new OrderBusiness();
        do {
            System.out.println("*************************** QUẢN LÝ ĐƠN HÀNG ***************************");
            System.out.println("1. Thêm đơn hàng");
            System.out.println("2. Hiển thị danh sách đơn hàng");
            System.out.println("3. Cập nhật trạng thái đơn hàng theo mã đơn hàng");
            System.out.println("4. Xóa đơn hàng theo mã đơn hàng");
            System.out.println("5. Tìm kiếm đơn hàng theo tên khách hàng");
            System.out.println("6. Thống kê tổng số đơn hàng");
            System.out.println("7. Thống kê tổng doanh thu các đơn hàng có trạng thái Delivered");
            System.out.println("8. Thống kê số lượng đơn hàng theo từng trạng thái");
            System.out.println("9. Tìm kiếm đơn hàng có giá trị lớn nhất");
            System.out.println("0. Thoát");
            System.out.println("************************************************************************");
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    System.out.println("Thực hiện: Thêm đơn hàng");
                    mm.createOrder(scanner);
                    break;
                case 2:
                    System.out.println("Thực hiện: Hiển thị danh sách đơn hàng");
                    mm.displayOrdersByPriceDESC();
                    break;
                case 3:
                    System.out.println("Thực hiện: Cập nhật trạng thái đơn hàng");
                    mm.updateStatusOrder(scanner);
                    break;
                case 4:
                    System.out.println("Thực hiện: Xóa đơn hàng");
                    mm.deleteOrder(scanner);
                    break;
                case 5:
                    System.out.println("Thực hiện: Tìm kiếm theo tên khách hàng");
                    mm.findCustomerByName(scanner);
                    break;
                case 6:
                    System.out.println("Thực hiện: Thống kê tổng số đơn hàng");
                    mm.statisticsOrders();
                    break;
                case 7:
                    System.out.println("Thực hiện: Thống kê doanh thu (Delivered)");
                    mm.statisticsOrderStatusDelivered();
                    break;
                case 8:
                    System.out.println("Thực hiện: Thống kê theo từng trạng thái");
                    mm.statisticsOrderByAllStatus();
                    break;
                case 9:
                    System.out.println("Thực hiện: Tìm đơn hàng giá trị lớn nhất");
                    mm.findOrderByMaxPrice();
                    break;
                case 0:
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (true);
    }
}

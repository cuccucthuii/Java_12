package HomeWork.Practice03;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class OrderBusiness {
    public static Order[] orders = new Order[100];
    public static int currentIndex = 0;

    //Thêm đơn hàng:
    //Thực hiện nhập dữ liệu đơn hàng mới và thêm vào danh sách đơn hàng (trạng thái mặc định là pending)
    //Thực hiện validate dữ liệu đầu vào theo yêu cầu, thông báo lỗi nếu vi phạm
    public void createOrder(Scanner scanner){
        orders[currentIndex] = new Order();
        orders[currentIndex].inputDataCreate(scanner);
        orders[currentIndex].setOrderStatus(Status.Pending);
        currentIndex++;
        System.out.println("Thêm mới thành công!");
    }

    //Hiển thị danh sách đơn hàng sắp xếp theo giá trị đơn hàng giảm dần
    public void displayOrdersByPriceDESC(){
        if (currentIndex == 0){
            System.out.println("Chưa có dữ liệu!");
            return;
        }
        for (int i = 0; i < currentIndex; i++) {
            for (int j = 0; j < currentIndex - i - 1; j++) {
                if (orders[j].getOrderAmount() < orders[j + 1].getOrderAmount()) {
                    Order order = orders[j];
                    orders[j] = orders[j + 1];
                    orders[j + 1] = order;
                }
            }
        }
        for (int i = 0; i < currentIndex; i++) {
            System.out.println(orders[i].toString());
        }
    }

    //Cập nhật trạng thái đơn hàng, chỉ cho phép chuyển từ Pending 🡪 Shipped 🡪 Delivered
    public void updateStatusOrder(Scanner scanner){
        if (currentIndex == 0){
            System.out.println("chưa có dữ liệu");
            return;
        }
        System.out.println("Nhập id hoá đơn cần cập nhật: ");
        int id = Integer.parseInt(scanner.nextLine());

        int indexUpdate = findOrderById(id);

        if (indexUpdate == -1){
            System.out.println("Không tìm thấy ID cần tìm");
            return;
        }
        System.out.println("Trạng thái hiện tại: "+orders[indexUpdate].getOrderStatus());
        while (true){
            if (orders[indexUpdate].getOrderStatus().equals(Status.Pending)){
                System.out.println("Xác nhận cập nhật trạng thái lên: Shipped");
                System.out.println("Y/N");
                String choice = scanner.nextLine();
                if (choice.equalsIgnoreCase("Y")){
                    orders[indexUpdate].setOrderStatus(Status.Shipped);
                    System.out.println("Cập nhật thành công!");
                    break;
                }else if (choice.equalsIgnoreCase("N")){
                    orders[indexUpdate].setOrderStatus(Status.Pending);
                    System.out.println("Huỷ cập nhật!");
                    return;
                }else{
                    System.out.println("Vui lòng chọn Y/N");
                    continue;
                }
            }
            if (orders[indexUpdate].getOrderStatus().equals(Status.Shipped)){
                System.out.println("Bạn có muốn cập nhật trạng thái lên: Delivered");
                System.out.println("Y/N");
                String choice = scanner.nextLine();
                if (choice.equalsIgnoreCase("Y")){
                    orders[indexUpdate].setOrderStatus(Status.Delivered);
                    System.out.println("Cập nhật thành công!");
                    break;
                }else if (choice.equalsIgnoreCase("N")){
                    orders[indexUpdate].setOrderStatus(Status.Shipped);
                    System.out.println("Huỷ cập nhât!");
                    return;
                }else{
                    System.out.println("Vui lòng chọn Y/N");
                    continue;
                }
            }
            if (orders[indexUpdate].getOrderStatus().equals(Status.Delivered)){
                System.out.println("Đơn hàng đã hoàn thành không thể tiếp tục cập nhật...");
                return;
            }
        }

    }

    //Xóa đơn hàng theo mã đơn hàng (chỉ được xóa khi trạng thái là pending)
    public void deleteOrder(Scanner scanner){
        if (currentIndex == 0){
            System.out.println("Chưa có dữ liệu!");
            return;
        }
        System.out.println("Nhập vào ID cần xoá: ");
        int id = Integer.parseInt(scanner.nextLine());
        int indexDelete = findOrderById(id);
        if (indexDelete == -1){
            System.out.println("Không tìm thấy ID");
            return;
        }
        System.out.println("Thông tin đơn hàng: "+orders[indexDelete].toString());
        while (true){
            if (orders[indexDelete].getOrderStatus().equals(Status.Pending)){
                System.out.println("Bạn xác nhận xoá: ");
                System.out.println("Y/N: ");
                String choice = scanner.nextLine();
                if (choice.equalsIgnoreCase("Y")){
                    for (int i = indexDelete; i < currentIndex - 1; i++) {
                        orders[i] = orders[i + 1];
                    }
                    currentIndex--;
                    System.out.println("Xoá thành công!");
                    break;
                }else if (choice.equalsIgnoreCase("N")){
                    System.out.println("Huỷ xoá!");
                    return;
                }else{
                    System.out.println("Vui lòng chọn Y/N");
                    continue;
                }
            }
            if (!orders[indexDelete].getOrderStatus().equals(Status.Pending)){
                System.out.println("Đơn hàng đã rời kho không thể xoá!");
                break;
            }
        }
    }
    //Tìm kiếm đơn hàng theo tên khách hàng (Không phân biệt hoa thường)
    public void findCustomerByName(Scanner scanner){
        if (currentIndex == 0){
            System.out.println("Chưa có dữ liệu!");
            return;
        }
        System.out.println("Nhập vào tên: ");
        String name = scanner.nextLine();
        boolean isFound = false;
        for (int i = 0; i < currentIndex; i++) {
            if (orders[i].getCustomerName().toLowerCase().contains(name.toLowerCase())){
                System.out.println("Thông tin đơn hàng của khách hàng "+orders[i].getCustomerName());
                isFound = true;
                System.out.println(orders[i].toString());
                System.out.println("------------------------------");
            }
        }
        if (isFound) {
            System.out.println("Không tìm thấy hoá đơn của " + name);
        }
    }

    //Thống kê
    //Tổng số đơn hàng
    public void statisticsOrders(){
        if (currentIndex == 0){
            System.out.println("Chưa có dữ liệu!");
            return;
        }
        System.out.println("Tổng số đơn hàng: "+currentIndex);
    }

    //Tổng doanh thu từ các đơn “Delivered”
    public void statisticsOrderStatusDelivered(){
        if (currentIndex == 0){
            System.out.println("CHưa có dữ liệu!");
            return;
        }
        int count = 0;
        float sum = 0;
        for (int i = 0; i < currentIndex; i++) {
            if (orders[i].getOrderStatus().equals(Status.Delivered)){
                count++;
                sum += orders[i].getOrderAmount();
            }
        }
        System.out.println("Tổng số đơn hàng có trạng thái: Delivered = "+count);
        System.out.println("Tổng giá trị: "+sum);
    }


    //Số lượng đơn hàng theo từng trạng thái
    public void statisticsOrderByAllStatus(){
        if (currentIndex == 0){
            System.out.println("chưa có dữ liệu");
            return;
        }
        int a = 0;
        int b = 0;
        int c = 0;
        for (int i = 0; i < currentIndex; i++) {
            if (orders[i].getOrderStatus().equals(Status.Pending)){
                a++;
            }else if (orders[i].getOrderStatus().equals(Status.Shipped)){
                b++;
            }else{
                c++;
            }
        }
        System.out.println("Số lượng đơn hàng theo từng trạng thái");
        System.out.println("1. Pending: "+a+" Đơn");
        System.out.println("2. Shipped: "+b+" Đơn");
        System.out.println("3. Delivered: "+c+" Đơn");
    }

    //Tìm đơn hàng có giá trị lớn nhất
    public void findOrderByMaxPrice(){
        if (currentIndex == 0){
            System.out.println("Chưa có dữ liệu!");
            return;
        }
        Order orderMax = orders[0];
        for (int i = 1; i < currentIndex; i++) {
            if (orders[i].getOrderAmount() > orderMax.getOrderAmount()){
                orderMax = orders[i];
            }
        }
        System.out.println("Đơn hàng có giá trị lớn nhất");
        System.out.println(orderMax.toString());
    }

    public int findOrderById(int id){
        for (int i = 0; i < currentIndex; i++) {
            if (orders[i].getOrderId() == id){
                return i;
            }
        }
        return -1;
    }
}

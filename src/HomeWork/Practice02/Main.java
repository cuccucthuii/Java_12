package HomeWork.Practice02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AppointmentBusiness ab =  new AppointmentBusiness();
        do {
            System.out.println("******************* QUẢN LÝ LỊCH HẸN *******************");
            System.out.println("1. Thêm lịch hẹn");
            System.out.println("2. Hiển thị danh sách lịch hẹn");
            System.out.println("3. Tìm kiếm lịch hẹn theo tên bệnh nhân");
            System.out.println("4. Cập nhật lịch hẹn theo mã lịch hẹn");
            System.out.println("5. Xóa lịch hẹn theo mã lịch hẹn");
            System.out.println("6. Thống kê");
            System.out.println("7. Thoát");
            System.out.println("********************************************************");
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("Bạn đã chọn: Thêm lịch hẹn");
                    ab.createAppointment(scanner);
                    break;
                case 2:
                    System.out.println("Bạn đã chọn: Hiển thị danh sách lịch hẹn");
                    ab.displayAppointmentDate();
                    break;
                case 3:
                    System.out.println("Bạn đã chọn: Tìm kiếm lịch hẹn theo tên bệnh nhân");
                    ab.searchAppointmentByName(scanner);
                    break;
                case 4:
                    System.out.println("Bạn đã chọn: Cập nhật lịch hẹn theo mã lịch hẹn");
                    ab.updateAppoinmentById(scanner);
                    break;
                case 5:
                    System.out.println("Bạn đã chọn: Xóa lịch hẹn theo mã lịch hẹn");
                    ab.deleteAppointmentById(scanner);
                    break;
                case 6:
                    System.out.println("Bạn đã chọn: Thống kê");
                    ab.statisticalAppointmentById();
                    break;
                case 7:
                    System.out.println("Đang thoát chương trình... Tạm biệt!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn lại (từ 1 đến 7).");
                    break;
            }
            System.out.println();

        } while (true);
    }
}

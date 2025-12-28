package HomeWork.Practice02;

import java.util.Scanner;

public class AppointmentBusiness {
    public static Appointment[] app = new Appointment[100];
    public static int currentIndex = 0;

    public void createAppointment(Scanner scanner) {
        System.out.println("Nhập thông tin lịch hẹn...");
        do {
            Appointment a = new Appointment();
            a.inputAppointment(scanner);

            if (isDuplicateId(a.getAppointmentId())) {
                System.err.println("Appointment ID is already exist");
                continue;
            }
            app[currentIndex] = a;
            currentIndex++;
            System.out.println("Thêm thành công!");
            break;
        } while (true);
    }

    public void displayAppointmentDate() {
        if (currentIndex == 0) {
            System.out.println("Chưa có data!");
            return;
        }
        System.out.println("Thông tin lịch hẹn!");
        for (int i = 0; i < currentIndex - 1; i++) {
            for (int j = 0; j < currentIndex - 1 - i; j++) {
                if (app[j].getAppointmentDate().isAfter(app[j + 1].getAppointmentDate())) {
                    Appointment a = app[j];
                    app[j] = app[j + 1];
                    app[j + 1] = a;
                }
            }
        }
        for (int i = 0; i < currentIndex; i++) {
            System.out.println(app[i].toString());
        }
    }

    public void searchAppointmentByName(Scanner scanner) {
        if (currentIndex == 0) {
            System.out.println("chưa có data!");
            return;
        }
        System.out.println("Nhập vào tên bệnh nhân: ");
        String name = scanner.nextLine();
        for (int i = 0; i < currentIndex; i++) {
            if (app[i].getPatientName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println(app[i].toString());
            }
        }
    }

    public void updateAppoinmentById(Scanner scanner) {
        if (currentIndex == 0) {
            System.out.println("Chưa có data!");
            return;
        }
        System.out.println("Nhập vào id: ");
        String id = scanner.nextLine();
        int currentUpdate = findAppointmentId(id);
        if (currentUpdate == -1) {
            System.out.println("Appointment ID not found!");
            return;
        }
        do {
            System.out.println("Lựa chọn thông tin cần cập nhật");
            System.out.println("1. Tên bệnh nhân");
            System.out.println("2. Số điện thoại");
            System.out.println("3. Ngày tạo");
            System.out.println("4. Tên bác sĩ");
            System.out.println("5. Thoát");
            System.out.println("Lựa chọn của bạn");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("Nhập vào tên: ");
                    app[currentUpdate].inputPatientName(scanner);
                    break;
                case 2:
                    System.out.println("Nhập vào SĐT: ");
                    app[currentUpdate].inputPhoneNumber(scanner);
                    break;
                case 3:
                    System.out.println("Nhập vào ngày tạo: ");
                    app[currentUpdate].inputDate(scanner);
                    break;
                case 4:
                    System.out.println("Nhập vào tên bác sĩ: ");
                    app[currentUpdate].inputDoctor(scanner);
                    break;
                case 5:
                    return;
                default:
                    System.out.println("1-5");
            }
        } while (true);
    }

    public void deleteAppointmentById(Scanner scanner) {
        if (currentIndex == 0) {
            System.out.println("Chưa có dữ liệu!");
            return;
        }
        System.out.println("Nhập vào id: ");
        String id = scanner.nextLine();

        int indexDelete = findAppointmentId(id);
        if (indexDelete == -1) {
            System.out.println("Appointment ID not found!");
            return;
        }
        System.out.println("Bạn có xác định muốn xoá lịch hẹn ID = " + app[indexDelete].getAppointmentId());
        while (true) {
            System.out.print("Y/N: ");
            String confirmDelete = scanner.nextLine();
            if (confirmDelete.equalsIgnoreCase("Y")) {
                for (int i = indexDelete; i < currentIndex; i++) {
                    app[i] = app[i + 1];
                }
                currentIndex--;
                System.out.println("Appointment deleted!");
                break;
            } else if (confirmDelete.equalsIgnoreCase("N")) {
                System.out.println("Cancel delete!");
                return;
            } else {
                System.out.println("Vui lòng nhập Y/N");
            }
        }
    }

    public void statisticalAppointmentById() {
        if (currentIndex == 0) {
            System.out.println("Chưa có dữ liệu!");
            return;
        }

        System.out.println("Tổng số lịch hẹn: " + currentIndex);


        System.out.println("Tổng số lịch hẹn theo bác sĩ: ");
        String[] doctors = new String[currentIndex];
        int[] lines = new int[currentIndex];
        int size = 0; // luu gia tri bac si

        for (int i = 0; i < currentIndex; i++) {
            String doctor = app[i].getDoctor();
            int index = -1;

            // tìm bác sĩ đã tồn tại chưa
            for (int j = 0; j < size; j++) {
                if (doctors[j].equalsIgnoreCase(doctor)) {
                    index = j;
                    break;
                }
            }
            if (index == -1) {
                doctors[size] = doctor;
                lines[size] = 1;
                size++;
            }else{
                lines[index]++;
            }
        }
        System.out.println("=== Thống kê lịch hẹn theo bác sĩ ===");
        for (int i = 0; i < size; i++) {
            System.out.println(doctors[i] + " : " + lines[i] + " lịch hẹn");
        }
    }

    public boolean isDuplicateId(String id) {
        for (int i = 0; i < currentIndex; i++) {
            if (app[i].getAppointmentId().equals(id)) {
                return true;
            }
        }
        return false;
    }

    public int findAppointmentId(String id) {
        for (int i = 0; i < currentIndex; i++) {
            if (app[i].getAppointmentId().equals(id.toUpperCase())) {
                return i;
            }
        }
        return -1;
    }
}

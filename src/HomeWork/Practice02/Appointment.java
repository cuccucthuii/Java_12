package HomeWork.Practice02;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;
import java.util.Scanner;

public class Appointment {
    //Các thuộc tính:
    private String appointmentId;
    private String patientName;
    private int phoneNumber;
    private LocalDate appointmentDate;
    private String doctor;

    public Appointment() {
    }

    public Appointment(String appointmentId, String patientName, int phoneNumber, LocalDate appointmentDate, String doctor) {
        this.appointmentId = appointmentId;
        this.patientName = patientName;
        this.phoneNumber = phoneNumber;
        this.appointmentDate = appointmentDate;
        this.doctor = doctor;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getDoctor() {
        return doctor;
    }

    public void setDoctor(String doctor) {
        this.doctor = doctor;
    }

    //Mã lịch hẹn (appointmentId): Chuỗi gồm 6 ký tự không trùng lặp
    //Tên bệnh nhân (patientName): là một chuỗi có từ 10-50 ký tự
    //Số điện thoại liên hệ (phoneNumber): là một chuỗi có định dạng số điện thoại di động tại Việt Nam
    //Ngày hẹn khám (appointmentDate): có kiểu dữ liệu LocalDate có định dạng dd/MM/yyyy
    //Bác sĩ phụ trách (doctor): là một chuỗi có tối đa 200 ký tự

    //Phương thức inputData(Scanner scanner): cho phép nhập đầy đủ thông tin của lịch khám bệnh
    //Ghi đè phương thức toString() để trả ra thông tin của lịch khám bệnh
    public void inputAppointment(Scanner scanner) {
        inputAppointmentId(scanner);
        inputPatientName(scanner);
        inputPhoneNumber(scanner);
        inputDate(scanner);
        inputDoctor(scanner);
    }

    @Override
    public String toString() {
        return "ID: "+appointmentId+" - Patient Name: "+patientName+" - PhoneNumber: "+phoneNumber+" - Date: "+appointmentDate+" - Doctor: "+doctor;
    }

    public void inputAppointmentId(Scanner scanner) {
        String regex = "^[A-Z0-9]{6}$";
        System.out.println("Enter appointment ID: ");
        while (true) {
            String appointmentId = scanner.nextLine();
            if (appointmentId.matches(regex)) {
                this.appointmentId = appointmentId;
                break;
            } else {
                System.err.println("Vui lòng nhập mã đúng định dạng ( A-Z0-9 )");
                continue;
            }
        }
    }

    public void inputPatientName(Scanner scanner) {
        String regex = "^[A-Za-z0-9 ]{10,50}$";
        System.out.println("Enter patient name: ");
        while (true) {
            String patientName = scanner.nextLine();
            if (patientName.matches(regex)) {
                this.patientName = patientName;
                break;
            } else {
                System.err.println("Nhập tên đúng định dạng a-z A-Z");
                continue;
            }
        }
    }

    public void inputPhoneNumber(Scanner scanner) {
        String regex = "^[0-9]{10}$";
        System.out.println("Enter phone number: ");
        while (true) {
            String phone = scanner.nextLine().trim();
            if (phone.matches(regex)) {
                this.phoneNumber = Integer.parseInt(phone);
                break;
            } else {
                System.out.println("Số điện thoại không đúng định dạng");
                continue;
            }
        }
    }

    public void inputDate(Scanner scanner) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("Enter date: ");
        while (true) {
            String date = scanner.nextLine().trim();
            try {
                this.appointmentDate = LocalDate.parse(date, formatter);
                break;
            }catch(DateTimeParseException dtpe){
                throw new RuntimeException(dtpe.getMessage()+" Valid Date");
            }
        }
    }

    public void inputDoctor(Scanner scanner) {
        System.out.println("Enter doctor name: ");
        while (true) {
            String doctor = scanner.nextLine().trim();
            if (doctor.length() > 200){
                System.err.println("Tên bác sĩ không quá 200 ký tự!");
                continue;
            }else{
                this.doctor = doctor;
                break;
            }
        }
    }
}

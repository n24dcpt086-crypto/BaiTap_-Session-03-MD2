import java.util.ArrayList;
import java.util.Scanner;

public class BaiTap3_Session3 {
    static ArrayList<Double> dsLuong = new ArrayList<>();
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhập lương nhân viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Tính tổng tiền thưởng");
            System.out.println("4. Thoát");
            System.out.print("Chọn chức năng: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    nhapLuong(sc);
                    break;
                case 2:
                    hienThiThongKe();
                    break;
                case 3:
                    tinhThuong();
                    break;
                case 4:
                    System.out.println("Kết thúc chương trình!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Chọn sai, nhập lại!");
            }
        } while (true);
    }
    public static void nhapLuong(Scanner sc) {
        while (true) {
            System.out.print("Nhập lương (-1 để kết thúc): ");
            double luong = sc.nextDouble();
            if (luong == -1) break;
            if (luong < 0 || luong > 500_000_000) {
                System.out.println("Lương không hợp lệ (0 - 500 triệu)!");
                continue;
            }
            dsLuong.add(luong);
            // Phân loại
            if (luong < 5_000_000) {
                System.out.println("=> Thu nhập thấp");
            } else if (luong <= 15_000_000) {
                System.out.println("=> Thu nhập trung bình");
            } else if (luong <= 50_000_000) {
                System.out.println("=> Thu nhập khá");
            } else {
                System.out.println("=> Thu nhập cao");
            }
        }
        if (!dsLuong.isEmpty()) {
            double tong = 0, max = dsLuong.get(0), min = dsLuong.get(0);
            for (double l : dsLuong) {
                tong += l;
                if (l > max) max = l;
                if (l < min) min = l;
            }
            System.out.println("\n--- Kết quả ---");
            System.out.println("Tổng nhân viên: " + dsLuong.size());
            System.out.println("Tổng lương: " + tong);
            System.out.println("Lương cao nhất: " + max);
            System.out.println("Lương thấp nhất: " + min);
        }
    }
    public static void hienThiThongKe() {
        if (dsLuong.isEmpty()) {
            System.out.println("Chưa có dữ liệu");
            return;
        }
        double tong = 0, max = dsLuong.get(0), min = dsLuong.get(0);
        for (double l : dsLuong) {
            tong += l;
            if (l > max) max = l;
            if (l < min) min = l;
        }
        double trungBinh = tong / dsLuong.size();
        System.out.println("\n--- Thống kê ---");
        System.out.println("Số nhân viên: " + dsLuong.size());
        System.out.println("Lương trung bình: " + trungBinh);
        System.out.println("Lương cao nhất: " + max);
        System.out.println("Lương thấp nhất: " + min);
        System.out.println("Tổng lương: " + tong);
    }
    public static void tinhThuong() {
        if (dsLuong.isEmpty()) {
            System.out.println("Chưa có dữ liệu");
            return;
        }
        double tongThuong = 0;
        for (double l : dsLuong) {
            double thuong = 0;
            if (l <= 5_000_000) {
                thuong = l * 0.05;
            } else if (l <= 15_000_000) {
                thuong = l * 0.10;
            } else if (l <= 50_000_000) {
                thuong = l * 0.15;
            } else if (l <= 100_000_000) {
                thuong = l * 0.20;
            } else {
                thuong = l * 0.25;
            }
            tongThuong += thuong;
        }
        System.out.println("Tổng tiền thưởng: " + tongThuong);
    }
}

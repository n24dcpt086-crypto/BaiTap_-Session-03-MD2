import java.util.Scanner;

public class BaiTap2_Session3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] diem = new double[100];
        int count = 0;
        double sum = 0;
        double max = -1;
        double min = 11;
        int choice;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhập điểm học viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    while (true) {
                        System.out.println("Nhập điểm (-1 để kết thúc): ");
                        double nhapDiem = sc.nextDouble();
                        if (nhapDiem == -1) {
                            break;
                        }
                        if (nhapDiem < 0 || nhapDiem > 10) {
                            System.out.println("Điểm phải từ 0-10!");
                            continue;
                        }
                        diem[count++] = nhapDiem;
                        sum += nhapDiem;
                        if (nhapDiem > max) max = nhapDiem;
                        if (nhapDiem < min) min = nhapDiem;
                        String xepLoai;
                        if (nhapDiem < 5) {
                            xepLoai = "Yếu";
                        } else if (nhapDiem < 7) {
                            xepLoai = "Trung Bình";
                        } else if (nhapDiem < 8) {
                            xepLoai = "Khá";
                        } else if (nhapDiem < 9) {
                            xepLoai = "Giỏi";
                        } else
                            xepLoai = "Xuất Sắc";
                    }
                    System.out.println("\n--- KẾT QUẢ NHẬP ---");
                    System.out.println("Số học viên: " + count);
                    System.out.println("Tổng điểm: " + sum);
                    System.out.println("Cao nhất: " + max);
                    System.out.println("Thấp nhất: " + min);
                    break;
                case 2:
                    if (count == 0) {
                        System.out.println("Chưa có dữ liệu");
                    } else {
                        double avg = sum / count;

                        System.out.println("\n--- THỐNG KÊ ---");
                        System.out.println("Số học viên: " + count);
                        System.out.println("Điểm trung bình: " + avg);
                        System.out.println("Cao nhất: " + max);
                        System.out.println("Thấp nhất: " + min);
                    }
                    break;
                case 3:
                    System.out.println("Kết thúc chương trình!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (true);
    }
}

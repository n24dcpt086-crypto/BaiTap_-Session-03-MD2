import java.util.Scanner;

public class BaiTap1_Session03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Tên Khách Hàng: ");
        String tenKhachhang = sc.nextLine();
        System.out.print("Tên sản phẩm: ");
        String tenSanpham = sc.nextLine();
        System.out.print("Giá sản phẩm: ");
        Double giaSanpham = sc.nextDouble();
        System.out.print("Số lượng mua: ");
        int soLuongmua = sc.nextInt();
        System.out.print("Khách có thẻ thành viên hay không (True/False): ");
        Boolean thanhVien = sc.nextBoolean();
        double thanhTien = giaSanpham * soLuongmua;
         double giamGia = 0;
         if (thanhVien) {
             giamGia = thanhTien * 0.1;
         }
             double tienSaugiam = thanhTien - giamGia;
             double vat = tienSaugiam * 0.08;
             double tongThanhtoan = tienSaugiam +vat;
        System.out.println("\n===== HÓA ĐƠN =====");
        System.out.println("Khách hàng: " + tenKhachhang);
        System.out.println("Sản phẩm: " + tenSanpham);
        System.out.println("Số lượng: " + soLuongmua);
        System.out.println("Đơn giá: " + giaSanpham);
        System.out.println("Thành tiền: " + thanhTien);
        System.out.println("Giảm giá: " + giamGia);
        System.out.println("VAT (8%): " + vat);
        System.out.println("Tổng thanh toán: " + tongThanhtoan);
    }
}

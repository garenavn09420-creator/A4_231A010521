package vn.edu.vhu.ltdd.a4events;

import java.util.List;

/**
 * Lớp tiện ích tách riêng logic thuần (tính toán, lịch sử và phân loại BMI)
 * giúp mã nguồn rõ ràng và dễ viết unit test mà không phụ thuộc giao diện.
 */
public final class BmiCalculatorLogic {

    public static final int MAX_HISTORY_SIZE = 5;
    public static final int BMI_UNDER = 0;
    public static final int BMI_NORMAL = 1;
    public static final int BMI_OVER = 2;
    public static final int BMI_OBESE = 3;

    private BmiCalculatorLogic() {
    }

    /**
     * Thêm một dòng kết quả vào đầu danh sách lịch sử và giữ tối đa {@code gioiHan} phần tử.
     */
    public static void themVaoLichSu(List<String> lichSu, String dongKetQua, int gioiHan) {
        if (lichSu == null || dongKetQua == null || dongKetQua.trim().isEmpty() || gioiHan <= 0) {
            return;
        }
        lichSu.add(0, dongKetQua);
        while (lichSu.size() > gioiHan) {
            lichSu.remove(lichSu.size() - 1);
        }
    }

    /**
     * Thực hiện phép tính bốn phép toán cơ bản.
     *
     * @throws ArithmeticException      nếu chia cho 0
     * @throws IllegalArgumentException nếu ký tự phép toán không hợp lệ
     */
    public static double tinhPhepToan(double a, double b, char phepToan) {
        double ketQua;
        switch (phepToan) {
            case '+':
                ketQua = a + b;
                break;
            case '-':
                ketQua = a - b;
                break;
            case '*':
                ketQua = a * b;
                break;
            case '/':
                if (b == 0.0) {
                    throw new ArithmeticException("Không thể chia cho 0");
                }
                ketQua = a / b;
                break;
            default:
                throw new IllegalArgumentException("Phép toán không hỗ trợ: " + phepToan);
        }
        return ketQua == 0.0 ? 0.0 : ketQua;
    }

    /**
     * Chuẩn hóa chiều cao sang mét.
     * Nếu giá trị > 3 thì hiểu là nhập theo centimet và tự chia 100.
     */
    public static double chuanHoaChieuCaoMet(double chieuCao) {
        return chieuCao > 3.0 ? chieuCao / 100.0 : chieuCao;
    }

    /**
     * Tính chỉ số BMI theo công thức cân nặng (kg) / (chiều cao (m))^2.
     *
     * @throws IllegalArgumentException nếu cân nặng hoặc chiều cao <= 0
     */
    public static double tinhChiSoBmi(double canNang, double chieuCao) {
        if (canNang <= 0.0 || chieuCao <= 0.0) {
            throw new IllegalArgumentException("Cân nặng và chiều cao phải lớn hơn 0");
        }
        double chieuCaoMet = chuanHoaChieuCaoMet(chieuCao);
        return canNang / (chieuCaoMet * chieuCaoMet);
    }

    /**
     * Phân loại mức BMI theo khuyến nghị của WHO cho khu vực châu Á:
     * - Dưới 18.5: Thiếu cân
     * - 18.5 - < 23: Bình thường
     * - 23 - < 25: Thừa cân
     * - Từ 25 trở lên: Béo phì
     */
    public static int xacDinhMucBmi(double bmi) {
        if (bmi < 18.5) {
            return BMI_UNDER;
        }
        if (bmi < 23.0) {
            return BMI_NORMAL;
        }
        if (bmi < 25.0) {
            return BMI_OVER;
        }
        return BMI_OBESE;
    }
}

package vn.edu.vhu.ltdd.a4events;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "A4_231A010521";

    private EditText edtSoA, edtSoB, edtCanNang, edtChieuCao;
    private TextView tvKetQua, tvBmi, tvPhanLoai;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        // ---- Ánh xạ view (sau setContentView) ----
        edtSoA = findViewById(R.id.edtSoA);
        edtSoB = findViewById(R.id.edtSoB);
        tvKetQua = findViewById(R.id.tvKetQua);
        edtCanNang = findViewById(R.id.edtCanNang);
        edtChieuCao = findViewById(R.id.edtChieuCao);
        tvBmi = findViewById(R.id.tvBmi);
        tvPhanLoai = findViewById(R.id.tvPhanLoai);

        Button btnCong = findViewById(R.id.btnCong);
        Button btnTru = findViewById(R.id.btnTru);
        Button btnNhan = findViewById(R.id.btnNhan);
        Button btnChia = findViewById(R.id.btnChia);
        Button btnXoa = findViewById(R.id.btnXoa);
        Button btnTinhBmi = findViewById(R.id.btnTinhBmi);

        // ---- Cách 1: mỗi nút một listener bằng biểu thức lambda ----
        btnCong.setOnClickListener(v -> tinhToan('+'));
        btnTru.setOnClickListener(v -> tinhToan('-'));

        // ---- Cách 2: một listener dùng chung, phân biệt bằng id ----
        View.OnClickListener listenerChung = v -> {
            int id = v.getId();
            if (id == R.id.btnNhan) {
                tinhToan('*');
            } else if (id == R.id.btnChia) {
                tinhToan('/');
            }
        };
        btnNhan.setOnClickListener(listenerChung);
        btnChia.setOnClickListener(listenerChung);

        btnXoa.setOnClickListener(v -> xoaTrang());
        btnTinhBmi.setOnClickListener(v -> tinhBmi());
    }

    // ==================== MÁY TÍNH ====================

    private void tinhToan(char phepToan) {
        edtSoA.setError(null);
        edtSoB.setError(null);

        String chuoiA = edtSoA.getText().toString().trim();
        String chuoiB = edtSoB.getText().toString().trim();

        // Lớp 1: kiểm tra rỗng và báo lỗi ngay trên ô nhập
        if (chuoiA.isEmpty()) {
            edtSoA.setError(getString(R.string.err_empty));
            edtSoA.requestFocus();
            return;
        }
        if (chuoiB.isEmpty()) {
            edtSoB.setError(getString(R.string.err_empty));
            edtSoB.requestFocus();
            return;
        }

        // Lớp 2: chuyển chuỗi sang số, bẫy lỗi định dạng
        double a;
        try {
            a = Double.parseDouble(chuoiA);
            if (!Double.isFinite(a)) {
                throw new NumberFormatException("Giá trị không hữu hạn: " + chuoiA);
            }
        } catch (NumberFormatException e) {
            Log.e(TAG, "Dữ liệu số A không phải số hợp lệ: '" + chuoiA + "'", e);
            edtSoA.setError(getString(R.string.err_not_number));
            edtSoA.requestFocus();
            Toast.makeText(this, R.string.err_not_number, Toast.LENGTH_SHORT).show();
            return;
        }

        double b;
        try {
            b = Double.parseDouble(chuoiB);
            if (!Double.isFinite(b)) {
                throw new NumberFormatException("Giá trị không hữu hạn: " + chuoiB);
            }
        } catch (NumberFormatException e) {
            Log.e(TAG, "Dữ liệu số B không phải số hợp lệ: '" + chuoiB + "'", e);
            edtSoB.setError(getString(R.string.err_not_number));
            edtSoB.requestFocus();
            Toast.makeText(this, R.string.err_not_number, Toast.LENGTH_SHORT).show();
            return;
        }

        // Lớp 3: kiểm tra miền giá trị (chia cho 0)
        if (phepToan == '/' && b == 0.0) {
            edtSoB.setError(getString(R.string.err_divide_zero));
            edtSoB.requestFocus();
            Toast.makeText(this, R.string.err_divide_zero, Toast.LENGTH_SHORT).show();
            return;
        }

        double ketQua = BmiCalculatorLogic.tinhPhepToan(a, b, phepToan);
        if (!Double.isFinite(ketQua)) {
            Log.e(TAG, "Kết quả tràn số: " + a + " " + phepToan + " " + b);
            Toast.makeText(this, R.string.err_overflow, Toast.LENGTH_SHORT).show();
            return;
        }

        String ketQuaHienThi = String.format(
                Locale.getDefault(),
                "%.2f %c %.2f = %.2f",
                a, phepToan, b, ketQua
        );
        tvKetQua.setText(ketQuaHienThi);
        Log.d(TAG, "Phép tính: " + ketQuaHienThi);
    }

    private void xoaTrang() {
        edtSoA.setText("");
        edtSoB.setText("");
        edtSoA.setError(null);
        edtSoB.setError(null);
        tvKetQua.setText(R.string.result_placeholder);
        edtSoA.requestFocus();
    }

    // ==================== BMI ====================

    private void tinhBmi() {
        edtCanNang.setError(null);
        edtChieuCao.setError(null);

        String chuoiCanNang = edtCanNang.getText().toString().trim();
        String chuoiChieuCao = edtChieuCao.getText().toString().trim();

        // Lớp 1: kiểm tra rỗng
        if (chuoiCanNang.isEmpty()) {
            edtCanNang.setError(getString(R.string.err_empty));
            edtCanNang.requestFocus();
            return;
        }
        if (chuoiChieuCao.isEmpty()) {
            edtChieuCao.setError(getString(R.string.err_empty));
            edtChieuCao.requestFocus();
            return;
        }

        // Lớp 2: kiểm tra định dạng số
        double canNang;
        try {
            canNang = Double.parseDouble(chuoiCanNang);
            if (!Double.isFinite(canNang)) {
                throw new NumberFormatException("Cân nặng không hợp lệ: " + chuoiCanNang);
            }
        } catch (NumberFormatException e) {
            Log.e(TAG, "Lỗi nhập cân nặng BMI: '" + chuoiCanNang + "'", e);
            edtCanNang.setError(getString(R.string.err_not_number));
            edtCanNang.requestFocus();
            Toast.makeText(this, R.string.err_not_number, Toast.LENGTH_SHORT).show();
            return;
        }

        double chieuCao;
        try {
            chieuCao = Double.parseDouble(chuoiChieuCao);
            if (!Double.isFinite(chieuCao)) {
                throw new NumberFormatException("Chiều cao không hợp lệ: " + chuoiChieuCao);
            }
        } catch (NumberFormatException e) {
            Log.e(TAG, "Lỗi nhập chiều cao BMI: '" + chuoiChieuCao + "'", e);
            edtChieuCao.setError(getString(R.string.err_not_number));
            edtChieuCao.requestFocus();
            Toast.makeText(this, R.string.err_not_number, Toast.LENGTH_SHORT).show();
            return;
        }

        // Lớp 3: kiểm tra miền giá trị (phải > 0)
        if (canNang <= 0.0) {
            edtCanNang.setError(getString(R.string.err_positive));
            edtCanNang.requestFocus();
            Toast.makeText(this, R.string.err_positive, Toast.LENGTH_SHORT).show();
            return;
        }
        if (chieuCao <= 0.0) {
            edtChieuCao.setError(getString(R.string.err_positive));
            edtChieuCao.requestFocus();
            Toast.makeText(this, R.string.err_positive, Toast.LENGTH_SHORT).show();
            return;
        }

        // Lớp 4: quy tắc nghiệp vụ (chấp nhận cả m và cm)
        double bmi = BmiCalculatorLogic.tinhChiSoBmi(canNang, chieuCao);
        if (!Double.isFinite(bmi)) {
            Log.e(TAG, "BMI vượt quá giới hạn: canNang=" + canNang + ", chieuCao=" + chieuCao);
            Toast.makeText(this, R.string.err_overflow, Toast.LENGTH_SHORT).show();
            return;
        }

        String bmiHienThi = String.format(Locale.getDefault(), "BMI = %.1f", bmi);
        String mucPhanLoai = phanLoai(bmi);
        tvBmi.setText(bmiHienThi);
        tvPhanLoai.setText(mucPhanLoai);
        Log.d(TAG, bmiHienThi + " - " + mucPhanLoai);
    }

    /**
     * Ngưỡng phân loại theo khuyến nghị của WHO cho khu vực châu Á.
     */
    private String phanLoai(double bmi) {
        int muc = BmiCalculatorLogic.xacDinhMucBmi(bmi);
        if (muc == BmiCalculatorLogic.BMI_UNDER) {
            return getString(R.string.bmi_under);
        }
        if (muc == BmiCalculatorLogic.BMI_NORMAL) {
            return getString(R.string.bmi_normal);
        }
        if (muc == BmiCalculatorLogic.BMI_OVER) {
            return getString(R.string.bmi_over);
        }
        return getString(R.string.bmi_obese);
    }
}

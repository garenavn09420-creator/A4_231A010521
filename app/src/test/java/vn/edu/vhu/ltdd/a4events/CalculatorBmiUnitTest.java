package vn.edu.vhu.ltdd.a4events;

import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class CalculatorBmiUnitTest {

    @Test
    public void testFourBasicOperations() {
        assertEquals(15.0, BmiCalculatorLogic.tinhPhepToan(12, 3, '+'), 0.0001);
        assertEquals(-7.5, BmiCalculatorLogic.tinhPhepToan(-5.5, 2, '-'), 0.0001);
        assertEquals(36.0, BmiCalculatorLogic.tinhPhepToan(12, 3, '*'), 0.0001);
        assertEquals(4.0, BmiCalculatorLogic.tinhPhepToan(12, 3, '/'), 0.0001);
    }

    @Test
    public void testDivideByZeroThrows() {
        assertThrows(ArithmeticException.class,
                () -> BmiCalculatorLogic.tinhPhepToan(12, 0, '/'));
    }

    @Test
    public void testBmiMetersAndCentimetersMatch() {
        double bmiMeters = BmiCalculatorLogic.tinhChiSoBmi(60, 1.70);
        double bmiCm = BmiCalculatorLogic.tinhChiSoBmi(60, 170);
        assertEquals(20.7612, bmiMeters, 0.001);
        assertEquals(bmiMeters, bmiCm, 0.0001);
    }

    @Test
    public void testBmiNonPositiveThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> BmiCalculatorLogic.tinhChiSoBmi(60, 0));
        assertThrows(IllegalArgumentException.class,
                () -> BmiCalculatorLogic.tinhChiSoBmi(-5, 1.70));
    }

    @Test
    public void testBmiWhoAsiaThresholds() {
        assertEquals(BmiCalculatorLogic.BMI_UNDER, BmiCalculatorLogic.xacDinhMucBmi(18.4));
        assertEquals(BmiCalculatorLogic.BMI_NORMAL, BmiCalculatorLogic.xacDinhMucBmi(18.5));
        assertEquals(BmiCalculatorLogic.BMI_NORMAL, BmiCalculatorLogic.xacDinhMucBmi(20.8));
        assertEquals(BmiCalculatorLogic.BMI_NORMAL, BmiCalculatorLogic.xacDinhMucBmi(22.9));
        assertEquals(BmiCalculatorLogic.BMI_OVER, BmiCalculatorLogic.xacDinhMucBmi(23.0));
        assertEquals(BmiCalculatorLogic.BMI_OVER, BmiCalculatorLogic.xacDinhMucBmi(24.9));
        assertEquals(BmiCalculatorLogic.BMI_OBESE, BmiCalculatorLogic.xacDinhMucBmi(25.0));
        assertEquals(BmiCalculatorLogic.BMI_OBESE, BmiCalculatorLogic.xacDinhMucBmi(30.2));
    }

    @Test
    public void testHistoryKeepsLatestFiveItems() {
        ArrayList<String> history = new ArrayList<>();
        for (int i = 1; i <= 7; i++) {
            BmiCalculatorLogic.themVaoLichSu(history, "Op " + i, BmiCalculatorLogic.MAX_HISTORY_SIZE);
        }
        assertEquals(5, history.size());
        assertEquals("Op 7", history.get(0));
        assertEquals("Op 6", history.get(1));
        assertEquals("Op 3", history.get(4));
    }
}

package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    @DisplayName("multiply: хоёр эерэг тоо")
    void multiplyPositive() {
        assertEquals(20, calc.multiply(4, 5));
    }

    @Test
    @DisplayName("multiply: тэгээр үржүүлэх")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(7, 0));
    }

    @Test
    @DisplayName("multiply: сөрөг тоогөөр үржүүлэх")
    void multiplyNegative() {
        assertEquals(-12, calc.multiply(-3, 4));
    }

    @Test
    @DisplayName("divide: энгийн хуваалт")
    void divideBasic() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: сөрөг тоог тэг рүү таслах хуваалт")
    void divideNegativeTruncatesTowardZero() {
        assertEquals(-3, calc.divide(-7, 2));
    }

    @Test
    @DisplayName("divide: тэгээр хуваах нь онцгой тохиолдол үүсгэнэ")
    void divideByZeroThrows() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class, () -> calc.divide(10, 0));
        assertEquals("0-д хуваах боломжгүй", ex.getMessage());
    }

    @Test
    @DisplayName("divide: тэг тоог хуваах")
    void divideZeroDividend() {
        assertEquals(0, calc.divide(0, 5));
    }

    @Test
    @DisplayName("percentOf: хоёр тооны хувь")
    void percentOfBasic() {
        assertEquals(25.0, calc.percentOf(50, 200));
    }

    @Test
    @DisplayName("percentOf: хуваарь тэг үед 0 буцаана")
    void percentOfZeroDivisorReturnsZero() {
        assertEquals(0.0, calc.percentOf(10, 0));
    }

    @Test
    @DisplayName("multiply: int халихад ArithmeticException")
    void multiplyOverflowThrows() {
        assertThrows(ArithmeticException.class, () -> calc.multiply(50000, 50000));
        assertThrows(ArithmeticException.class, () -> calc.multiply(Integer.MIN_VALUE, -1));
    }

    @Test
    @DisplayName("divide: MIN_VALUE / -1 халихад ArithmeticException")
    void divideMinValueByMinusOneThrows() {
        assertThrows(ArithmeticException.class, () -> calc.divide(Integer.MIN_VALUE, -1));
    }

    @Test
    @DisplayName("percentOf: тэг тоог хуваах")
    void percentOfZeroDividend() {
        assertEquals(0.0, calc.percentOf(0, 5));
    }
}

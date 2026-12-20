package mn.edu.must.sqat;

/**
 * Лаб 15 — Энгийн тооны машин.
 *
 * <p>Үйлдлүүд: add, subtract, multiply, divide, percentOf.
 * multiply болон divide нь int халилтыг чимээгүй өнгөрүүлэхгүй.</p>
 */
public final class Calculator {

    /** Хоёр тооны нийлбэр. */
    public int add(int a, int b) {
        return a + b;
    }

    /** Хоёр тооны ялгавар. */
    public int subtract(int a, int b) {
        return a - b;
    }

    /**
     * Хоёр тооны үржвэр.
     *
     * @throws ArithmeticException үр дүн int-д багтахгүй (overflow) үед
     */
    public int multiply(int a, int b) {
        return Math.multiplyExact(a, b);
    }

    /**
     * Хоёр тоог хуваасан тэг рүү таслах бүхэл ногдож (жишээ: -7 / 2 == -3).
     *
     * <p>b == 0 үед IllegalArgumentException гарна.</p>
     *
     * @throws ArithmeticException a == Integer.MIN_VALUE ба b == -1 үед
     *         (үр дүн 2147483648 нь int-д багтахгүй)
     */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("0-д хуваах боломжгүй");
        }
        if (a == Integer.MIN_VALUE && b == -1) {
            throw new ArithmeticException("integer overflow");
        }
        return a / b;
    }

    /** Хоёр тооны хувь (b == 0 үед 0). */
    public double percentOf(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a * 100.0 / b;
    }
}

package mn.edu.must.sqat;

/**
 * Лаб 15 — Энгийн тооны машин.
 *
 * <p>Үйлдлүүд: add, subtract, multiply, divide, percentOf.
 * int үйлдлүүд бүгд халилтыг чимээгүй өнгөрүүлэхгүй, ArithmeticException шиднэ.</p>
 */
public final class Calculator {

    /**
     * Хоёр тооны нийлбэр.
     *
     * @throws ArithmeticException үр дүн int-д багтахгүй (overflow) үед
     */
    public int add(int a, int b) {
        return Math.addExact(a, b);
    }

    /**
     * Хоёр тооны ялгавар.
     *
     * @throws ArithmeticException үр дүн int-д багтахгүй (overflow) үед
     */
    public int subtract(int a, int b) {
        return Math.subtractExact(a, b);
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
     * <p>b == 0 үед IllegalArgumentException гарна. Exception-ий бодлого:
     * буруу оролт бол IllegalArgumentException, үр дүн int-д багтахгүй бол
     * ArithmeticException.</p>
     *
     * @throws ArithmeticException a == Integer.MIN_VALUE ба b == -1 үед
     *         (үр дүн 2147483648 нь int-д багтахгүй)
     */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("0-д хуваах боломжгүй");
        }
        // Math.divideExact нь Java 18+ шаардлагатай (pom: release 17), тиймээс
        // overflow тохиолдлыг гараар шалгана. MIN_VALUE / -1 = 2^31 нь int-д багтахгүй.
        if (a == Integer.MIN_VALUE && b == -1) {
            throw new ArithmeticException("int халилт: Integer.MIN_VALUE / -1");
        }
        return a / b;
    }

    /**
     * Хоёр тооны хувь. Хуваарь тэг байх нь хувь тооцооны тодорхойлогдсон
     * тохиолдол тул exception-ийн оронд 0 буцаана (divide-ээс ялгаатай).
     */
    public double percentOf(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a * 100.0 / b;
    }
}

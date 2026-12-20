package mn.edu.must.sqat;
/**
 * Лаб 15 — Энгийн тооны машин.
 *
 * <p>add, subtract, multiply, divide үйлдлүүд.</p>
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

    /** Хоёр тооны үржвэр. Overflow үед ArithmeticException шидэнэ. */
    public int multiply(int a, int b) {
        return Math.multiplyExact(a, b);
    }

    /**
     * Бүхэл тооны хуваалт (Java-ийн дүрмээр 0 руу таслагдана: -7 / 2 = -3).
     *
     * @throws IllegalArgumentException b == 0 үед
     */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("0-д хуваах боломжгүй");
        }
        return a / b;
    }
    /** a ni b-iin hed huv ve. b == 0 uyed 0 butsaana. */
    public double percentOf(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a * 100.0 / b;
    }
}

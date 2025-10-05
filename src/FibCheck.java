/**
 * Клас для представлення числа Фібоначчі та перевірки, чи воно є трикутним.
 * @author Markiyan
 * @version 1.0
 */
public class FibCheck {
    private int index;     // Номер числа у послідовності
    private long value;    // Значення числа

    /**
     * Конструктор для створення об’єкта числа Фібоначчі.
     * @param index номер числа
     * @param value значення числа
     */
    public FibCheck(int index, long value) {
        this.index = index;
        this.value = value;
    }

    /**
     * Повертає номер числа у послідовності.
     * @return номер числа
     */
    public int getIndex() {
        return index;
    }

    /**
     * Повертає значення числа Фібоначчі.
     * @return значення
     */
    public long getValue() {
        return value;
    }

    /**
     * Перевіряє, чи є число трикутним.
     * @return true якщо число є трикутним, інакше false
     */
    public boolean isTriangular() {
        double n = (Math.sqrt(1 + 8 * value) - 1) / 2;
        return n == Math.floor(n);
    }
}

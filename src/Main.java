/**
 * Головний клас програми для роботи з послідовністю Фібоначчі.
 * і перевіряє, які з них є трикутними.
 */
public class Main {

    /**
     * Обчислює M перших чисел Фібоначчі.
     * @param m кількість чисел
     * @return масив об’єктів FibonacciNumber
     */
    public static FibCheck[] generateFibonacci(int m) {
        FibCheck[] arr = new FibCheck[m];
        long a = 1, b = 1;

        for (int i = 0; i < m; i++) {
            long current = (i < 2) ? 1 : a + b;
            if (i >= 2) {
                a = b;
                b = current;
            }
            arr[i] = new FibCheck(i + 1, current);
        }

        return arr;
    }

    /**
     * Головна функція програми. Зчитує дані, виконує обчислення та виводить результати.
     * @param args аргументи командного рядка (перший аргумент - кількість M)
     */
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);

        int m;
        if (args.length > 0) {
            m = Integer.parseInt(args[0]);
        } else {
            System.out.print("Введіть кількість перших чисел Фібоначчі (M): ");
            m = sc.nextInt();
        }

        FibCheck[] fibNumbers = generateFibonacci(m);

        System.out.println("\nПерші " + m + " чисел Фібоначчі:");
        for (FibCheck num : fibNumbers) {
            System.out.printf("F(%d) = %d", num.getIndex(), num.getValue());
            if (num.isTriangular()) {
                System.out.print(" - трикутне число");
            }
            System.out.println();
        }
    }
}

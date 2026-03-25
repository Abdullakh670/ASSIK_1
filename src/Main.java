import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // --- АВТОМАТИЧЕСКИЕ ПРОВЕРКИ ---

        System.out.println("=== Задание 1 (Сумма квадратов) ===");
        System.out.println("n=4. Ожидаем 30. Результат: " + sumOfSquares(4));

        System.out.println("\n=== Задание 2 (Сумма массива) ===");
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("Первые 3 элемента. Ожидаем 6. Результат: " + sumArray(arr, 3));

        System.out.println("\n=== Задание 3 (Сумма чисел) ===");
        System.out.println("Сумма до 5. Ожидаем 15. Результат: " + sumPositiveIntegers(5));

        System.out.println("\n=== Задание 4 (Сумма степеней) ===");
        System.out.println("База 4, степень 3. Ожидаем 85. Результат: " + sumPowers(4, 3));

        System.out.println("\n=== Задание 7 (Спираль) ===");
        System.out.println("Спираль 3x3:");
        printSpiral(3);

        System.out.println("\n=== Задание 8 (Последовательности) ===");
        System.out.println("N=2, K=3:");
        printSequences(2, 3, "");

        System.out.println("\n=== Задание 9 (Перестановки) ===");
        System.out.println("Для строки 'AB':");
        permutations("AB".toCharArray(), 0);

        System.out.println("\n=== Задание 10 (Степень двойки) ===");
        System.out.println("Число 8: " + isPowerOfTwo(8) + " (Ожидаем true)");
        System.out.println("Число 10: " + isPowerOfTwo(10) + " (Ожидаем false)");
        System.out.println("Число 32: " + isPowerOfTwo(32) + " (Ожидаем true)");

        // --- ПРОВЕРКИ С РУЧНЫМ ВВОДОМ ---

        Scanner sc = new Scanner(System.in);

        System.out.println("\n=== Задание 5 (Реверс чисел) ===");
        System.out.println("Введите число N, нажмите Enter, затем введите N чисел:");
        int n5 = sc.nextInt();
        System.out.print("Результат: ");
        reverseSequence(sc, n5);
        System.out.println(); // перенос строки

        System.out.println("\n=== Задание 6 (Реверс строк) ===");
        System.out.println("Введите число N, нажмите Enter, затем введите N строк:");
        int n6 = sc.nextInt();
        System.out.println("Результат:");
        reverseStrings(sc, n6);

        sc.close();
    }

    // ==========================================
    // ВСЕ 10 МЕТОДОВ (РЕШЕНИЯ ЗАДАЧ)
    // ==========================================

    // Задача 1: возвращает сумму квадратов первых n положительных целых чисел[cite: 3, 4].
    public static int sumOfSquares(int n) {
        if (n <= 1) return 1;
        return (n * n) + sumOfSquares(n - 1);
    }

    // Задача 2: возвращает сумму первых n элементов массива[cite: 8, 9].
    public static int sumArray(int[] arr, int n) {
        if (n <= 0) return 0;
        return arr[n - 1] + sumArray(arr, n - 1);
    }

    // Задача 3: вычисляет сумму первых n положительных целых чисел[cite: 10].
    public static int sumPositiveIntegers(int n) {
        if (n <= 1) return n;
        return n + sumPositiveIntegers(n - 1);
    }

    // Задача 4: возвращает сумму первых n степеней базы b[cite: 11, 12].
    public static int sumPowers(int b, int n) {
        if (n == 0) return 1;
        return (int) Math.pow(b, n) + sumPowers(b, n - 1);
    }

    // Задача 5: отображает заданную последовательность в обратном порядке (без массивов и циклов)[cite: 17, 18].
    public static void reverseSequence(Scanner sc, int n) {
        if (n == 0) return;
        int value = sc.nextInt();
        reverseSequence(sc, n - 1);
        System.out.print(value);
    }

    // Задача 6: отображает заданную последовательность строк в обратном порядке (без циклов)[cite: 22, 23, 24].
    public static void reverseStrings(Scanner sc, int n) {
        if (n == 0) return;
        String str = sc.next();
        reverseStrings(sc, n - 1);
        System.out.println(str);
    }

    // Задача 7: Подготовка квадрата NxN [cite: 37]
    public static void printSpiral(int n) {
        int[][] matrix = new int[n][n];
        fillSpiral(matrix, 1, 0, n - 1, 0, n - 1);

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }

    // Задача 7: Заполнение по спирали с помощью рекурсии[cite: 38].
    public static void fillSpiral(int[][] matrix, int val, int top, int bottom, int left, int right) {
        if (top > bottom || left > right) return;

        for (int i = left; i <= right; i++) matrix[top][i] = val++;
        for (int i = top + 1; i <= bottom; i++) matrix[i][right] = val++;
        if (top < bottom) {
            for (int i = right - 1; i >= left; i--) matrix[bottom][i] = val++;
        }
        if (left < right) {
            for (int i = bottom - 1; i >= top + 1; i--) matrix[i][left] = val++;
        }

        fillSpiral(matrix, val, top + 1, bottom - 1, left + 1, right - 1);
    }

    // Задача 8: вывод всех последовательностей длины n от 1 до k[cite: 52].
    public static void printSequences(int n, int k, String prefix) {
        if (n == 0) {
            System.out.println(prefix);
            return;
        }
        for (int i = 1; i <= k; i++) {
            printSequences(n - 1, k, prefix + i);
        }
    }

    // Задача 9: печать всех перестановок символов[cite: 97].
    public static void permutations(char[] arr, int currentIndex) {
        if (currentIndex == arr.length - 1) {
            System.out.println(String.valueOf(arr));
            return;
        }
        for (int i = currentIndex; i < arr.length; i++) {
            swap(arr, currentIndex, i);
            permutations(arr, currentIndex + 1);
            swap(arr, currentIndex, i);
        }
    }

    // Вспомогательный метод для Задачи 9 (смена элементов местами)
    private static void swap(char[] arr, int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // Задача 10: проверка, является ли число степенью двойки. Без глобальных переменных и без вызова вспомогательных функций[cite: 114, 115, 116].
    public static boolean isPowerOfTwo(int n) {
        if (n <= 0) return false;
        if (n == 1) return true;
        if (n % 2 != 0) return false;
        return isPowerOfTwo(n / 2);
    }
}
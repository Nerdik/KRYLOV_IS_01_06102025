public class Main {
    public static void main(String[] args) {
        createVariables();
        printGreeting("Иван");
        checkIfNegative(-10);
        printNumberSign(25);
        printNumbersDivisibleByThree();
    }

    // Задание 1: Создание переменных
    private static void createVariables() {
        byte smallNumber = 127;
        short mediumNumber = 32000;
        int largeNumber = 2_000_000;
        long hugeNumber = 9_223_372_036_854_775_807L;
        float decimalFloat = 2.71828f;
        double decimalDouble = -1.41421356237;
        char symbol = '©';
        boolean flag = false;
    }

    // Задание 2: Приветствие
    private static void printGreeting(String userName) {
        System.out.println("Привет, " + userName + "!");
    }

    // Задание 3: Проверка на отрицательность
    private static boolean checkIfNegative(int value) {
        if (value < 0) {
            return true;
        }
        else {
            return false;
        }
    }

    // Задание 4: Печать знака числа
    private static void printNumberSign(int num) {
        if (num < 0) {
            System.out.println("Передано отрицательное число.");
        }
        else {
            System.out.println("Передано положительное число.");
        }
    }

    // Задание 5: Последовательность чисел, кратных 3
    private static void printNumbersDivisibleByThree() {
        for (int i = 1000; i >= 0; i--) {
            if (i % 3 == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println(); // Переход на новую строку после вывода всех чисел
    }
}
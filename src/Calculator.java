
// Импорт класса Scanner для ввода данных с консоли
import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Консольный калькулятор");
        System.out.println("Поддерживаемые операции: +, -, *, /, //, %, ^");
        System.out.println("Для выхода введите  'exit'");

        //Главный цикл программы
        while (true) {
            System.out.print("\nВведите выражение ");
            String input = scanner.nextLine();

            //Проверка на выход
            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Выход ");
                break;
            }

            //Основная логика программы
            processExpression(input);

        }
        scanner.close();
    }

    // Метод для подсчета пробелов в строке
    public static int countSpaces(String str) {
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' ') {
                count++;
            }
        }
        return count;
    }

    public static void processExpression(String expression) {
        //Обработка логики калькулятора


        // Сначала проверяем валидность выражения
        if (!isValidExpression(expression)) {
            return; // если выражение невалидно, прекращаем обработку
        }

        // Разбиваем выражение на части (уже знаем, что оно валидное)
        String[] parts = expression.split(" ");

        // Парсим числа
        double a = Double.parseDouble(parts[0]);
        String operator = parts[1];
        double b = Double.parseDouble(parts[2]);

        //Вычисление выражения
        double result = calculate(a,b,operator);

        //Вывод результата
        System.out.println("Результат: " + formatResult(result));


        //return true;
    }

    public static boolean isValidExpression(String expression) {

        // Проверяем, что строка не пустая
        if (expression == null || expression.trim().isEmpty()) {
            System.out.println("Ошибка: пустое выражение");
            return false;
        }

        // Проверяем количество пробелов
        int spaceCount = countSpaces(expression);
        if (spaceCount != 2) {
            System.out.println("Ошибка: В выражении должно быть ровно два пробела.");
            System.out.println("Формат: число[пробел]оператор[пробел]число");
            System.out.println("Пример: 10 + 5");
            return false;
        }

        // Разбиваем выражение на части
        String[] parts = expression.split(" ");


        // Должно быть 3 части: число, оператор, число
        if (parts.length != 3) {
            System.out.println("Ошибка: неверный формат. Используйте: число оператор число");
            return false;
        }
        // Проверяем, что первая и третья части - числа
        try {
            Double.parseDouble(parts[0]);
            Double.parseDouble(parts[2]);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: неверный формат чисел");
            return false;
        }

        // Проверяем поддерживаемые операторы
        String operator = parts[1];
        if (!operator.matches("[+\\-*/%\\^]|//")) {
            System.out.println("Ошибка: неподдерживаемая операция '" + operator + "'");
            return false;
        }

        // ВАЖНО: Проверка деления на ноль
        if ((operator.equals("/") || operator.equals("//") || operator.equals("%")) && Double.parseDouble(parts[2]) == 0) {
            System.out.println("Ошибка: деление на ноль невозможно.");
            return false;
        }

        return true;
    }

    // Главная функция-калькулятор, которая выбирает нужную операцию
    public static double calculate(double a, double b, String operator) {
        // Используем switch для выбора операции
        return switch (operator) {
            case "+" -> sum(a, b);
            case "-" -> subtract(a, b);
            case "*" -> multiply(a, b);
            case "/" -> divide(a, b);
            case "//" -> intDivide(a, b);
            case "^" -> power(a, b);
            case "%" -> modulus(a, b);
            // Эта строка не должна выполняться, т.к. оператор уже проверен в validateExpression
            default -> throw new UnsupportedOperationException("Неизвестный оператор: " + operator);
        };
    }


    // === Ниже идут отдельные функции для каждой математической операции ===

    // Сложение
    public static double sum(double a, double b) {
        return a + b;
    }

    // Вычитание
    public static double subtract(double a, double b) {
        return a - b;
    }

    // Умножение
    public static double multiply(double a, double b) {
        return a * b;
    }

    // Деление с проверкой на ноль
    public static double divide(double a, double b) {
        if (b != 0) {
            return a / b;  // выполняем деление
        }
        else
        {
            // Бросаем исключение с понятным сообщением
            throw new ArithmeticException("деление на ноль невозможно.");
        }




    }

    // Целочисленное деление
    public static double intDivide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("деление на ноль невозможно.");
        }
        // Приводим результат к целому числу (отбрасываем дробную часть)
        return (int) (a / b);
    }

    // Возведение в степень (используем стандартную функцию Math.pow)
    public static double power(double a, double b) {
        return Math.pow(a, b);
    }

    // Остаток от деления
    public static double modulus(double a, double b) {
        return a % b;
    }

    // Метод для форматирования результата (убирает .0 у целых чисел)
    public static String formatResult(double result) {
        if (result == (long) result) {
            return String.valueOf((long) result);
        } else {
            return String.valueOf(result);
        }
    }

}




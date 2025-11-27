import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class bmstu {
    public static int findMax(List<Integer> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("Список не может быть пустым или null");
        }

        // Преобразование списка в массив Integer[]
        Integer[] array = list.toArray(new Integer[0]);

        // Поиск максимума в массиве
        int max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ввод количества элементов
        System.out.print("Введите количество элементов в массиве: ");
        int count = scanner.nextInt();

        // Проверка на корректность количества элементов
        if (count <= 0) {
            System.out.println("Количество элементов должно быть положительным числом!");
            return;
        }

        // Создание списка для хранения элементов
        List<Integer> numbers = new ArrayList<>();

        // Ввод элементов массива
        System.out.println("Введите элементы массива:");
        for (int i = 0; i < count; i++) {
            System.out.print("Элемент " + (i + 1) + ": ");
            int number = scanner.nextInt();
            numbers.add(number);
        }

        // Нахождение и вывод максимума
        try {
            int max = findMax(numbers);
            System.out.println("Максимальный элемент в массиве: " + max);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        scanner.close();
    }
}
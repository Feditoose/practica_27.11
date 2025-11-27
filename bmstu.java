import java.util.List;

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
}
package collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public final class Task1Collections {

    private Task1Collections() {
    }

    public static void run(int n) {
        System.out.println("=== Задание 1: Коллекции ===");

        // a) Массив из N случайных чисел от 0 до 100
        int[] array = new int[n];
        Random random = new Random();
        for (int i = 0; i < n; i++) {
            array[i] = random.nextInt(101);
        }
        System.out.println("a) Исходный массив: " + Arrays.toString(array));

        // b) На основе массива создаём список List
        List<Integer> list = new ArrayList<>();
        for (int value : array) {
            list.add(value);
        }
        System.out.println("b) Список: " + list);

        // c) Сортировка по возрастанию
        Collections.sort(list);
        System.out.println("c) По возрастанию: " + list);

        // d) Сортировка в обратном порядке
        Collections.sort(list, Collections.reverseOrder());
        System.out.println("d) По убыванию: " + list);

        // e) Перемешивание списка
        Collections.shuffle(list);
        System.out.println("e) Перемешанный список: " + list);

        // f) Циклический сдвиг на 1 элемент
        Collections.rotate(list, 1);
        System.out.println("f) Циклический сдвиг на 1: " + list);

        // g) Только уникальные элементы (встречающиеся ровно 1 раз)
        List<Integer> unique = new ArrayList<>();
        for (Integer value : list) {
            if (Collections.frequency(list, value) == 1 && !unique.contains(value)) {
                unique.add(value);
            }
        }
        System.out.println("g) Только уникальные (freq == 1): " + unique);

        // h) Только дублирующиеся элементы (встречающиеся > 1 раза, без повторов)
        List<Integer> duplicates = new ArrayList<>();
        for (Integer value : list) {
            if (Collections.frequency(list, value) > 1 && !duplicates.contains(value)) {
                duplicates.add(value);
            }
        }
        System.out.println("h) Только дублирующиеся (freq > 1): " + duplicates);

        // i) Получение массива из списка
        Integer[] resultArray = list.toArray(new Integer[0]);
        System.out.println("i) Массив из списка: " + Arrays.toString(resultArray));

        // j) Количество вхождений каждого числа в массив
        List<Integer> arrayAsList = Arrays.asList(resultArray);
        Set<Integer> printed = new HashSet<>();
        System.out.println("j) Количество вхождений каждого числа:");
        for (Integer value : resultArray) {
            if (printed.add(value)) {
                int count = Collections.frequency(arrayAsList, value);
                System.out.println("   " + value + " -> " + count);
            }
        }
    }
}
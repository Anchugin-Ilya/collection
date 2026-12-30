package collections;

import java.util.HashMap;
import java.util.Map;

public final class Task5MapSwap {

    private Task5MapSwap() {
    }

    public static <K, V> Map<V, K> swap(Map<K, V> source) {
        Map<V, K> result = new HashMap<>();
        for (Map.Entry<K, V> entry : source.entrySet()) {
            result.put(entry.getValue(), entry.getKey());
        }
        return result;
    }

    public static void run() {
        System.out.println("\n=== Задание 5: Инверсия Map ===");
        Map<String, Integer> original = new HashMap<>();
        original.put("один", 1);
        original.put("два", 2);
        original.put("три", 3);

        Map<Integer, String> swapped = swap(original);
        System.out.println("Исходная Map: " + original);
        System.out.println("Перевёрнутая Map: " + swapped);
    }
}
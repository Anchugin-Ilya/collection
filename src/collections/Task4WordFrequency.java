package collections;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class Task4WordFrequency {

    private static final Pattern WORD_PATTERN = Pattern.compile("[a-zA-Z]+");

    private Task4WordFrequency() {
    }

    public static void run(String text) {
        System.out.println("\n=== Задание 4: Частота слов (HashMap) ===");
        Map<String, Integer> frequencyMap = new HashMap<>();

        Matcher matcher = WORD_PATTERN.matcher(text);
        while (matcher.find()) {
            String word = matcher.group().toLowerCase(Locale.ROOT);
            frequencyMap.put(word, frequencyMap.getOrDefault(word, 0) + 1);
        }

        frequencyMap.forEach((word, count) -> System.out.println(word + " -> " + count));
    }
}
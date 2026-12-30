package collections;

import java.util.Iterator;

public final class PrimesGeneratorTest {

    private PrimesGeneratorTest() {
    }

    public static void run(int n) {
        System.out.println("\n=== Задание 2: PrimesGenerator ===");
        PrimesGenerator generator = new PrimesGenerator(n);

        System.out.print("Прямой порядок (Iterator): ");
        Iterator<Integer> forward = generator.iterator();
        while (forward.hasNext()) {
            System.out.print(forward.next() + (forward.hasNext() ? ", " : ""));
        }
        System.out.println();

        System.out.print("Обратный порядок (Iterator): ");
        Iterator<Integer> reverse = generator.reverseIterator();
        while (reverse.hasNext()) {
            System.out.print(reverse.next() + (reverse.hasNext() ? ", " : ""));
        }
        System.out.println();
    }
}
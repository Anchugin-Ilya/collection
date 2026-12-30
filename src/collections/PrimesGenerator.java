package collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class PrimesGenerator implements Iterable<Integer> {
    private final List<Integer> primes = new ArrayList<>();

    public PrimesGenerator(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Количество простых чисел не может быть отрицательным");
        }
        int candidate = 2;
        while (primes.size() < count) {
            if (isPrime(candidate)) {
                primes.add(candidate);
            }
            candidate++;
        }
    }

    private static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        for (int divisor = 2; (long) divisor * divisor <= number; divisor++) {
            if (number % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public Iterator<Integer> iterator() {
        return primes.iterator();
    }

    public Iterator<Integer> reverseIterator() {
        return new Iterator<>() {
            private int index = primes.size() - 1;

            @Override
            public boolean hasNext() {
                return index >= 0;
            }

            @Override
            public Integer next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return primes.get(index--);
            }
        };
    }
}
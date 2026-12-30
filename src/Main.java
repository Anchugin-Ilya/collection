import collections.PrimesGeneratorTest;
import collections.Task1Collections;
import collections.Task3SetsDemo;
import collections.Task4WordFrequency;
import collections.Task5MapSwap;

public class Main {

    public static void main(String[] args) {
        // Лабораторная по коллекциям (Lab 7.5)
        Task1Collections.run(15);
        PrimesGeneratorTest.run(10);
        Task3SetsDemo.run();
        Task4WordFrequency.run(
                "Hello world! Hello Java. World of Java is great, hello WORLD."
        );
        Task5MapSwap.run();
    }
}
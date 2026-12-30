package collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public final class Task3SetsDemo {

    private Task3SetsDemo() {
    }

    public static void run() {
        System.out.println("\n=== Задание 3: Human и Set ===");

        List<Human> humans = new ArrayList<>(List.of(
                new Human("Иван", "Иванов", 20),
                new Human("Пётр", "Петров", 25),
                new Human("Анна", "Иванова", 20),
                new Human("Сергей", "Смирнов", 20),
                new Human("Алексей", "Иванов", 30),
                new Human("Мария", "Кузнецова", 22),
                new Human("Иван", "Иванов", 20) // полный дубликат первого
        ));

        System.out.println("Исходный список:");
        humans.forEach(h -> System.out.println("  " + h));

        // a) HashSet
        Set<Human> hashSet = new HashSet<>(humans);
        System.out.println("\na) HashSet (порядок не гарантируется):");
        hashSet.forEach(h -> System.out.println("  " + h));

        // b) LinkedHashSet (в задании опечатка LinkedListSet)
        Set<Human> linkedHashSet = new LinkedHashSet<>(humans);
        System.out.println("\nb) LinkedHashSet (сохраняет порядок добавления):");
        linkedHashSet.forEach(h -> System.out.println("  " + h));

        // c) TreeSet с естественной сортировкой (Comparable)
        Set<Human> treeSetNatural = new TreeSet<>(humans);
        System.out.println("\nc) TreeSet (естественная сортировка Comparable):");
        treeSetNatural.forEach(h -> System.out.println("  " + h));

        // d) TreeSet с компаратором по фамилии
        Set<Human> treeSetByLastName = new TreeSet<>(new HumanComparatorByLastName());
        treeSetByLastName.addAll(humans);
        System.out.println("\nd) TreeSet (компаратор по фамилии):");
        treeSetByLastName.forEach(h -> System.out.println("  " + h));

        // e) TreeSet с анонимным компаратором по возрасту
        Set<Human> treeSetByAge = new TreeSet<>(new Comparator<Human>() {
            @Override
            public int compare(Human first, Human second) {
                return Integer.compare(first.getAge(), second.getAge());
            }
        });
        treeSetByAge.addAll(humans);
        System.out.println("\ne) TreeSet (анонимный компаратор по возрасту):");
        treeSetByAge.forEach(h -> System.out.println("  " + h));

        /*
         * f) Почему выводы отличаются:
         *
         * 1. HashSet хранит элементы в хеш-таблице, поэтому порядок обхода
         *    зависит от hashCode() и не гарантируется. Дубликаты определяются
         *    через equals() и hashCode(). В списке был один точный дубликат
         *    (Иван Иванов 20), поэтому он удалён.
         *
         * 2. LinkedHashSet (в задании опечатка «LinkedListSet») является
         *    наследником HashSet, но дополнительно хранит двусвязный список,
         *    поэтому сохраняет порядок вставки. Дубликаты также определяются
         *    через equals()/hashCode().
         *
         * 3. TreeSet хранит элементы в красно-чёрном дереве и сортирует их.
         *    При использовании Comparable (пункт c) сортировка идёт по фамилии,
         *    имени и возрасту. Уникальность определяется методом compareTo() == 0,
         *    а не equals()/hashCode().
         *
         * 4. В пункте d компаратор сравнивает ТОЛЬКО по фамилии. Поэтому все
         *    люди с фамилией «Иванов/Иванова» считаются «равными» (compare == 0),
         *    и в TreeSet попадёт только первый из них — остальные будут отброшены!
         *
         * 5. В пункте e анонимный компаратор сравнивает ТОЛЬКО по возрасту.
         *    Все люди с одинаковым возрастом (например, 20 лет) считаются
         *    дубликатами, поэтому в TreeSet останется только один человек
         *    для каждого возраста.
         */
    }
}
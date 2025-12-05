package task1;

import java.util.Comparator;
public class Main {
    public static void main(String[] args) {
        // Створення колекції рядків
        MyCollection<String> stringCollection = new MyCollection<>();
        stringCollection.add("Яблуко");
        stringCollection.add("Банан");
        stringCollection.add("Апельсин");
        stringCollection.add("Груша");
        stringCollection.add("Виноград");

        System.out.println("=== Послідовний обхід (звичайний порядок) ===");
        MyIterator<String> seqIterator = stringCollection.createIterator();
        while (seqIterator.hasNext()) {
            System.out.println(seqIterator.next());
        }

        System.out.println("\n=== Обхід за алфавітом (за зростанням) ===");
        MyIterator<String> sortedIterator = stringCollection.createSortedIterator(
                Comparator.naturalOrder()
        );
        while (sortedIterator.hasNext()) {
            System.out.println(sortedIterator.next());
        }

        System.out.println("\n=== Обхід за алфавітом (за спаданням) ===");
        MyIterator<String> reverseSortedIterator = stringCollection.createSortedIterator(
                Comparator.reverseOrder()
        );
        while (reverseSortedIterator.hasNext()) {
            System.out.println(reverseSortedIterator.next());
        }

        System.out.println("\n=== Зворотний обхід ===");
        MyIterator<String> reverseIterator = stringCollection.createReverseIterator();
        while (reverseIterator.hasNext()) {
            System.out.println(reverseIterator.next());
        }

        // Демонстрація з числами
        System.out.println("\n========== КОЛЕКЦІЯ ЧИСЕЛ ==========");
        MyCollection<Integer> numberCollection = new MyCollection<>();
        numberCollection.add(42);
        numberCollection.add(15);
        numberCollection.add(88);
        numberCollection.add(3);
        numberCollection.add(67);

        System.out.println("\n=== Послідовний обхід чисел ===");
        MyIterator<Integer> numSeqIterator = numberCollection.createIterator();
        while (numSeqIterator.hasNext()) {
            System.out.println(numSeqIterator.next());
        }

        System.out.println("\n=== Числа за зростанням ===");
        MyIterator<Integer> numAscIterator = numberCollection.createSortedIterator(
                Comparator.naturalOrder()
        );
        while (numAscIterator.hasNext()) {
            System.out.println(numAscIterator.next());
        }

        System.out.println("\n=== Числа за спаданням ===");
        MyIterator<Integer> numDescIterator = numberCollection.createSortedIterator(
                Comparator.reverseOrder()
        );
        while (numDescIterator.hasNext()) {
            System.out.println(numDescIterator.next());
        }
    }
}

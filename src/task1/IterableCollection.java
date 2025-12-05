package task1;

import java.util.Comparator;
/**
 * Інтерфейс колекції, що створює ітератори
 */
public interface IterableCollection<T> {
    MyIterator<T> createIterator();
    MyIterator<T> createSortedIterator(Comparator<T> comparator);
}
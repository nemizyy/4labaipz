package task1;

import java.util.ArrayList;
import java.util.Comparator;

/**
 * Колекція, що інкапсулює ArrayList
 */
public class MyCollection<T> implements IterableCollection<T> {
    private ArrayList<T> items = new ArrayList<>();

    public void add(T item) {
        items.add(item);
    }

    public int size() {
        return items.size();
    }

    // Користувач НЕ має прямого доступу до ArrayList!

    @Override
    public MyIterator<T> createIterator() {
        return new SequentialIterator<>(items);
    }

    @Override
    public MyIterator<T> createSortedIterator(Comparator<T> comparator) {
        return new SortedIterator<>(items, comparator);
    }

    public MyIterator<T> createReverseIterator() {
        return new ReverseIterator<>(items);
    }
}

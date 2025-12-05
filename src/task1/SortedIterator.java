package task1;

import java.util.*;
/**
 * Ітератор з сортуванням за заданим критерієм
 */
public class SortedIterator<T> implements MyIterator<T> {
    private ArrayList<T> sortedItems;
    private int currentIndex = 0;

    public SortedIterator(ArrayList<T> items, Comparator<T> comparator) {
        this.sortedItems = new ArrayList<>(items);
        Collections.sort(sortedItems, comparator);
    }

    @Override
    public boolean hasNext() {
        return currentIndex < sortedItems.size();
    }

    @Override
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException("Немає більше елементів");
        }
        return sortedItems.get(currentIndex++);
    }

    @Override
    public void reset() {
        currentIndex = 0;
    }
}

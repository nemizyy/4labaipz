package task1;

import java.util.ArrayList;
import java.util.NoSuchElementException;
/**
 * Ітератор у зворотному порядку (додатковий приклад гнучкості)
 */
public class ReverseIterator<T> implements MyIterator<T> {
    private ArrayList<T> items;
    private int currentIndex;

    public ReverseIterator(ArrayList<T> items) {
        this.items = new ArrayList<>(items);
        this.currentIndex = items.size() - 1;
    }

    @Override
    public boolean hasNext() {
        return currentIndex >= 0;
    }

    @Override
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException("Немає більше елементів");
        }
        return items.get(currentIndex--);
    }

    @Override
    public void reset() {
        currentIndex = items.size() - 1;
    }
}

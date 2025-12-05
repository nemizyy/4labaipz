package task1;

import java.util.ArrayList;
import java.util.NoSuchElementException;

public class SequentialIterator<T> implements MyIterator<T> {
    private ArrayList<T> items;
    private int currentIndex = 0;

    public SequentialIterator(ArrayList<T> items) {
        this.items = new ArrayList<>(items);
    }

    @Override
    public boolean hasNext() {
        return currentIndex < items.size();
    }

    @Override
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException("Немає більше елементів");
        }
        return items.get(currentIndex++);
    }

    @Override
    public void reset() {
        currentIndex = 0;
    }
}

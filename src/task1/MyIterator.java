package task1;

/**
 * Інтерфейс ітератора для обходу елементів
 */
public interface MyIterator<T> {
    boolean hasNext();
    T next();
    void reset();
}
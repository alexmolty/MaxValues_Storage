package Storage;

import java.util.Arrays;

public class Storage<T> {
    private T[] data;
    private int size;

    @SuppressWarnings("unchecked")
    public Storage() {
        this.size = 0;
        this.data = (T[]) new Object[10];
    }

    void add(T value) {
        if(value == null) {
            throw new IllegalArgumentException("Cannot add null value to storage");
        }
        if(size == data.length) {
            data = Arrays.copyOf(data, data.length * 2);
        }
        data[size] = value;
        size++;
    }

    void addAll(T... elements) {
        if(elements == null) {
            throw new IllegalArgumentException("Cannot add null values to storage");
        }
        for (T element : elements) {
            add(element);
        }
    }

    T get(int index) {
        if(index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index " + index + " is out of bounds");
        }
        return data[index];
    }

    T remove(int index) {
        T element = get(index);
        if(index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index " + index + " is out of bounds");
        }
        for(int i = index; i < size-1; i++) {
            data[i] = data[i+1];
        }
        data[size-1] = null;
        size--;
        return element;
    }

    int size() {
        return size;
    }

    @Override
    public String toString() {
        T[] elements = Arrays.copyOf(data, size);
        return Arrays.toString(elements);
    }
}

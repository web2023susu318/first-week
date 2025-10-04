package MyCollections;

import java.util.Arrays;

public class MyArrayList<T> {
    private Object[] data;
    private int size;

    public MyArrayList() {
        data = new Object[10];
        size = 0;
    }


    public void add(T x) {
        capacityRegulator();
        data[size++] = x;
    }

    public T get(int index) {
        checkIndex(index);
        return (T) data[index];

    }

    public boolean remove(T x) {
        for (int i = 0; i < size; i++) {
            if (data[i].equals(x)) {
                for (int j = i; j < size - 1; j++) {
                    data[j] = data[j + 1];
                }
                data[--size] = null;
                return true;
            }
        }
        return false;
    }

    public T remove(int index) {
        checkIndex(index);
        T removed = (T) data[index];
        for (int j = index; j < size - 1; j++) {
            data[j] = data[j + 1];
        }
        data[--size] = null;
        return removed;
    }

    public void addAll(MyArrayList<T> other) {
        for (int i = 0; i < other.size(); i++) {
            add(other.get(i));
        }
    }

    public int size() {
        return size;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс " + index + " вне диапазона");
        }
    }

    private void capacityRegulator() {
        if (size == data.length) {
            data = Arrays.copyOf(data, data.length * 2);
        }
    }

    @Override
    public String toString() {
        Object[] actualdata = Arrays.copyOf(data, size);
        return Arrays.toString(actualdata);
    }


}

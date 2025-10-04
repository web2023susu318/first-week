package MyCollections;

import java.util.LinkedList;

public class MyHashSet<T> {
    private static final int INITIAL_CAPACITY = 16;

    private LinkedList[] buckets;


    public MyHashSet() {
        buckets = new LinkedList[INITIAL_CAPACITY];
        for (int i = 0; i < buckets.length; i++) {
            buckets[i] = new LinkedList<>();
        }
    }

    public void addElement(T key) {
        int index = getBucketIndex(key);
        LinkedList<T> bucket = buckets[index];
        if (!bucket.contains(key)) {
            bucket.add(key);
        }
    }

    public void removeElement(T key) {
        int index = getBucketIndex(key);

        LinkedList<T> bucket = buckets[index];

        if (bucket.contains(key)) {
            bucket.remove(key);
        }
    }

    public boolean contains(T key) {
        int index = getBucketIndex(key);
        LinkedList<T> bucket = buckets[index];

        return bucket.contains(key);
    }

    private int getBucketIndex(T key) {
        return Math.abs(key.hashCode()) % buckets.length;
    }

    @Override
    public String toString() {
        String result = "";
        for (LinkedList<T> bucket : buckets) {
            for (T item : bucket) {
                result += item + " ";
            }
        }
        return result;
    }
}

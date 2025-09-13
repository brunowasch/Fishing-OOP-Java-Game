package Play;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Collections;

public class Inventory <T> {
    private final int capacity;
    private final List<T> items;

    public Inventory(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Inventory capacity must be at least 1.");
        }
        this.capacity = capacity;
        this.items = new ArrayList<>(capacity);
    }
    public int getCapacity() {
        return this.capacity;
    }
    public List<T> getItems() {
        return Collections.unmodifiableList(items);
    }
    public void add (T item) {
        if(item == null) {
            throw new IllegalArgumentException("Item mustn't be null");
        }
        if(items.size() >= capacity) {
            throw new IllegalStateException("Inventory is full. You can remove another item to free space.");
        } else {
            items.add(item);
        }
    }
    public boolean remove (T item) {
        if (item == null) {
            throw new IllegalArgumentException("You can't remove an item that doesn't exist.");
        }
        return items.remove(item);
    }
    public int getSize() {
        return items.size();
    }
    public boolean isFull() {
        return items.size() >= capacity;
    }
    public boolean isEmpty() {
        return items.isEmpty();
    }
    public void clear() {
        items.clear();
    }
    public String toString() {
        return "Inventory: { Size: " + getSize() + " | Capacity: " + getCapacity() + " | Items: " + getItems() + " }";
    }
}
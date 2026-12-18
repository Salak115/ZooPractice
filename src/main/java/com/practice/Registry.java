package com.practice;

import java.util.HashMap;
import java.util.Map;

public class Registry<T> {
    private Map<String, T> items = new HashMap<>();

    public void register(String name, T item) {
        items.put(name, item);
    }

    public T get(String name) throws NotFoundException {
        T item = items.get(name);
        if (item == null) {
            throw new NotFoundException("Nothing is registered under the name: " + name);
        }
        return item;
    }

    public boolean contains(String name) {
        return items.containsKey(name);
    }
}
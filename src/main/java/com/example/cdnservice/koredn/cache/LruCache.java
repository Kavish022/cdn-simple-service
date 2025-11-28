package com.example.cdnservice.koredn.cache;
import java.util.LinkedHashMap;
import java.util.Map;
public class LruCache<K, V> {

    private final int maxSize;
    private final Map<K, V> map;

    public LruCache(int maxSize) {
        this.maxSize = maxSize;
        this.map = new LinkedHashMap<>(maxSize, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
                return size() > maxSize;
            }
        };
    }

    public synchronized void put(K key, V value) {
        map.put(key, value);
    }

    public synchronized V get(K key) {
        return map.get(key);
    }

    public synchronized boolean contains(K key) {
        return map.containsKey(key);
    }
}

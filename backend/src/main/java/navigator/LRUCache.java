package navigator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Custom LRU (Least Recently Used) Cache built with a HashMap + Doubly Linked List.
 * Both get() and put() run in O(1) time.
 * Space Complexity: O(capacity)
 */
public class LRUCache<K, V> {
    private static class Node<K, V> {
        K key;
        V value;
        Node<K, V> prev;
        Node<K, V> next;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<K, Node<K, V>> map;
    private final Node<K, V> head; // sentinel for most recently used side
    private final Node<K, V> tail; // sentinel for least recently used side

    public LRUCache(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0");
        }
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.head = new Node<>(null, null);
        this.tail = new Node<>(null, null);
        head.next = tail;
        tail.prev = head;
    }

    public V get(K key) {
        Node<K, V> node = map.get(key);
        if (node == null) {
            return null;
        }
        moveToFront(node);
        return node.value;
    }

    /**
     * Inserts or updates a key-value pair.
     * Returns the evicted key if capacity was exceeded, otherwise null.
     */
    public K put(K key, V value) {
        Node<K, V> existing = map.get(key);
        if (existing != null) {
            existing.value = value;
            moveToFront(existing);
            return null;
        }

        K evictedKey = null;
        if (map.size() >= capacity) {
            Node<K, V> lru = tail.prev;
            if (lru != head) {
                removeNode(lru);
                map.remove(lru.key);
                evictedKey = lru.key;
            }
        }

        Node<K, V> newNode = new Node<>(key, value);
        insertAtFront(newNode);
        map.put(key, newNode);
        return evictedKey;
    }

    public int size() {
        return map.size();
    }

    public int getCapacity() {
        return capacity;
    }

    public List<K> getKeysMostRecentFirst() {
        List<K> keys = new ArrayList<>();
        Node<K, V> current = head.next;
        while (current != tail) {
            keys.add(current.key);
            current = current.next;
        }
        return keys;
    }

    private void moveToFront(Node<K, V> node) {
        removeNode(node);
        insertAtFront(node);
    }

    private void insertAtFront(Node<K, V> node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    private void removeNode(Node<K, V> node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
}
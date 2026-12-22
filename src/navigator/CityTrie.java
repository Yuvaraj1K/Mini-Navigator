package navigator;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Trie (Prefix Tree) for fast, case-insensitive city name autocomplete.
 * Insert / Prefix lookup time complexity: O(L), where L is word/prefix length.
 */
public class CityTrie {
    private static class TrieNode {
        // TreeMap keeps suggestions sorted alphabetically
        final Map<Character, TrieNode> children = new TreeMap<>();
        boolean isEndOfWord;
        String originalName;
    }

    private final TrieNode root = new TrieNode();

    public void insert(String cityName) {
        if (cityName == null || cityName.isBlank()) {
            return;
        }
        TrieNode current = root;
        String normalized = cityName.trim().toLowerCase();
        for (char ch : normalized.toCharArray()) {
            current = current.children.computeIfAbsent(ch, k -> new TrieNode());
        }
        current.isEndOfWord = true;
        current.originalName = cityName.trim();
    }

    public List<String> suggest(String prefix, int limit) {
        List<String> results = new ArrayList<>();
        if (prefix == null || limit <= 0) {
            return results;
        }

        TrieNode current = root;
        String normalized = prefix.trim().toLowerCase();
        for (char ch : normalized.toCharArray()) {
            current = current.children.get(ch);
            if (current == null) {
                return results;
            }
        }

        collectSuggestions(current, results, limit);
        return results;
    }

    private void collectSuggestions(TrieNode node, List<String> results, int limit) {
        if (results.size() >= limit) {
            return;
        }
        if (node.isEndOfWord && node.originalName != null) {
            results.add(node.originalName);
        }
        for (TrieNode child : node.children.values()) {
            collectSuggestions(child, results, limit);
            if (results.size() >= limit) {
                return;
            }
        }
    }
}
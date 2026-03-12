import java.util.*;

class TrieNode {
    Map<Character, TrieNode> children = new HashMap<>();
    boolean isEnd = false;
}

public class AutocompleteSystem {

    private TrieNode root = new TrieNode();

    // HashMap for query frequency
    private HashMap<String, Integer> queryFrequency = new HashMap<>();

    // Insert query into Trie
    public void insertQuery(String query) {

        TrieNode node = root;

        for (char c : query.toCharArray()) {

            node.children.putIfAbsent(c, new TrieNode());

            node = node.children.get(c);
        }

        node.isEnd = true;

        queryFrequency.put(query,
                queryFrequency.getOrDefault(query, 0) + 1);
    }

    // DFS to collect all queries from prefix node
    private void collectQueries(TrieNode node,
                                String prefix,
                                List<String> results) {

        if (node.isEnd) {
            results.add(prefix);
        }

        for (char c : node.children.keySet()) {

            collectQueries(node.children.get(c),
                    prefix + c,
                    results);
        }
    }

    // Search suggestions
    public List<String> search(String prefix) {

        TrieNode node = root;

        for (char c : prefix.toCharArray()) {

            if (!node.children.containsKey(c)) {
                return new ArrayList<>();
            }

            node = node.children.get(c);
        }

        List<String> results = new ArrayList<>();

        collectQueries(node, prefix, results);

        // Top 10 suggestions using heap
        PriorityQueue<String> pq =
                new PriorityQueue<>((a, b) ->
                        queryFrequency.get(a) - queryFrequency.get(b));

        for (String q : results) {

            pq.offer(q);

            if (pq.size() > 10) {
                pq.poll();
            }
        }

        List<String> suggestions = new ArrayList<>();

        while (!pq.isEmpty()) {
            suggestions.add(pq.poll());
        }

        Collections.reverse(suggestions);

        return suggestions;
    }

    // Update frequency for new searches
    public void updateFrequency(String query) {

        queryFrequency.put(query,
                queryFrequency.getOrDefault(query, 0) + 1);

        insertQuery(query);
    }

    public static void main(String[] args) {

        AutocompleteSystem system =
                new AutocompleteSystem();

        // Insert sample queries
        system.insertQuery("java tutorial");
        system.insertQuery("javascript");
        system.insertQuery("java download");
        system.insertQuery("java tutorial");
        system.insertQuery("java features");
        system.insertQuery("java tutorial");

        // Search prefix
        List<String> suggestions = system.search("jav");

        System.out.println("Suggestions:");

        int rank = 1;

        for (String s : suggestions) {

            System.out.println(rank + ". " + s +
                    " (" + system.queryFrequency.get(s) + " searches)");

            rank++;
        }

        // Update frequency
        system.updateFrequency("java 21 features");

        System.out.println("\nUpdated Frequency:");
        System.out.println("java 21 features → " +
                system.queryFrequency.get("java 21 features"));
    }
}
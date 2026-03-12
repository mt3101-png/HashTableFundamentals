import java.util.*;

public class PlagiarismDetector {

    // HashMap for n-gram -> documents mapping
    private HashMap<String, Set<String>> ngramIndex = new HashMap<>();

    private int N = 5; // 5-gram size

    // Extract n-grams from document
    public List<String> extractNGrams(String text) {

        List<String> ngrams = new ArrayList<>();

        String[] words = text.toLowerCase().split("\\s+");

        for (int i = 0; i <= words.length - N; i++) {

            StringBuilder sb = new StringBuilder();

            for (int j = 0; j < N; j++) {
                sb.append(words[i + j]).append(" ");
            }

            ngrams.add(sb.toString().trim());
        }

        return ngrams;
    }

    // Add document to index
    public void addDocument(String docId, String text) {

        List<String> ngrams = extractNGrams(text);

        for (String ngram : ngrams) {

            ngramIndex.putIfAbsent(ngram, new HashSet<>());

            ngramIndex.get(ngram).add(docId);
        }
    }

    // Analyze document for plagiarism
    public void analyzeDocument(String docId, String text) {

        List<String> ngrams = extractNGrams(text);

        HashMap<String, Integer> matchCount = new HashMap<>();

        for (String ngram : ngrams) {

            if (ngramIndex.containsKey(ngram)) {

                for (String existingDoc : ngramIndex.get(ngram)) {

                    matchCount.put(existingDoc,
                            matchCount.getOrDefault(existingDoc, 0) + 1);
                }
            }
        }

        System.out.println("Analyzing: " + docId);
        System.out.println("Extracted " + ngrams.size() + " n-grams");

        for (String doc : matchCount.keySet()) {

            int matches = matchCount.get(doc);

            double similarity = (matches * 100.0) / ngrams.size();

            System.out.println("Found " + matches + " matching n-grams with " + doc);

            System.out.printf("Similarity: %.2f%%", similarity);

            if (similarity > 60) {
                System.out.println(" (PLAGIARISM DETECTED)");
            } else if (similarity > 10) {
                System.out.println(" (suspicious)");
            } else {
                System.out.println(" (safe)");
            }
        }
    }

    // Main method
    public static void main(String[] args) {

        PlagiarismDetector detector = new PlagiarismDetector();

        String essay089 = "machine learning improves systems using data and algorithms to learn automatically";

        String essay092 = "machine learning improves systems using data and algorithms to learn automatically from patterns";

        String essay123 = "machine learning improves systems using data and algorithms to learn automatically from patterns in data science";

        detector.addDocument("essay_089.txt", essay089);
        detector.addDocument("essay_092.txt", essay092);

        detector.analyzeDocument("essay_123.txt", essay123);
    }
}
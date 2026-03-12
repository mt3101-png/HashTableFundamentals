import java.util.*;

class Transaction {

    int id;
    int amount;
    String merchant;
    String account;
    long timestamp;

    Transaction(int id, int amount, String merchant, String account, long timestamp) {
        this.id = id;
        this.amount = amount;
        this.merchant = merchant;
        this.account = account;
        this.timestamp = timestamp;
    }

    public String toString() {
        return "id:" + id + " amount:" + amount;
    }
}

public class TransactionAnalyzer {

    List<Transaction> transactions = new ArrayList<>();

    public void addTransaction(Transaction t) {
        transactions.add(t);
    }

    // Classic Two-Sum
    public void findTwoSum(int target) {

        HashMap<Integer, Transaction> map = new HashMap<>();

        for (Transaction t : transactions) {

            int complement = target - t.amount;

            if (map.containsKey(complement)) {

                System.out.println("Two-Sum Match: "
                        + map.get(complement) + " + " + t);
            }

            map.put(t.amount, t);
        }
    }

    // Two-Sum with 1-hour window
    public void findTwoSumWithWindow(int target) {

        HashMap<Integer, Transaction> map = new HashMap<>();

        for (Transaction t : transactions) {

            int complement = target - t.amount;

            if (map.containsKey(complement)) {

                Transaction other = map.get(complement);

                if (Math.abs(t.timestamp - other.timestamp) <= 3600000) {

                    System.out.println("Two-Sum within 1 hour: "
                            + other + " + " + t);
                }
            }

            map.put(t.amount, t);
        }
    }

    // Duplicate detection
    public void detectDuplicates() {

        HashMap<String, List<Transaction>> map = new HashMap<>();

        for (Transaction t : transactions) {

            String key = t.amount + "-" + t.merchant;

            map.putIfAbsent(key, new ArrayList<>());

            map.get(key).add(t);
        }

        for (String key : map.keySet()) {

            List<Transaction> list = map.get(key);

            if (list.size() > 1) {

                System.out.println("Duplicate detected for "
                        + key + " → " + list);
            }
        }
    }

    // K-Sum (simple recursive approach)
    public void findKSum(int k, int target) {

        List<Integer> nums = new ArrayList<>();

        for (Transaction t : transactions) {
            nums.add(t.amount);
        }

        kSumHelper(nums, target, k, 0, new ArrayList<>());
    }

    private void kSumHelper(List<Integer> nums,
                            int target,
                            int k,
                            int start,
                            List<Integer> path) {

        if (k == 0 && target == 0) {

            System.out.println("K-Sum Match: " + path);
            return;
        }

        if (k == 0) return;

        for (int i = start; i < nums.size(); i++) {

            path.add(nums.get(i));

            kSumHelper(nums,
                    target - nums.get(i),
                    k - 1,
                    i + 1,
                    path);

            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {

        TransactionAnalyzer analyzer =
                new TransactionAnalyzer();

        long now = System.currentTimeMillis();

        analyzer.addTransaction(new Transaction(1, 500, "StoreA", "acc1", now));
        analyzer.addTransaction(new Transaction(2, 300, "StoreB", "acc2", now + 1000));
        analyzer.addTransaction(new Transaction(3, 200, "StoreC", "acc3", now + 2000));
        analyzer.addTransaction(new Transaction(4, 500, "StoreA", "acc4", now + 3000));

        System.out.println("Classic Two-Sum:");
        analyzer.findTwoSum(500);

        System.out.println("\nTwo-Sum with Time Window:");
        analyzer.findTwoSumWithWindow(500);

        System.out.println("\nDuplicate Detection:");
        analyzer.detectDuplicates();

        System.out.println("\nK-Sum:");
        analyzer.findKSum(3, 1000);
    }
}
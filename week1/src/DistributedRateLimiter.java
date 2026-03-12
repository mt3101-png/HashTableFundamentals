import java.util.HashMap;

class TokenBucket {

    int tokens;
    int maxTokens;
    double refillRate; // tokens per second
    long lastRefillTime;

    TokenBucket(int maxTokens, double refillRate) {
        this.maxTokens = maxTokens;
        this.refillRate = refillRate;
        this.tokens = maxTokens;
        this.lastRefillTime = System.currentTimeMillis();
    }

    // Refill tokens based on elapsed time
    private void refill() {
        long now = System.currentTimeMillis();
        double seconds = (now - lastRefillTime) / 1000.0;

        int tokensToAdd = (int) (seconds * refillRate);

        if (tokensToAdd > 0) {
            tokens = Math.min(maxTokens, tokens + tokensToAdd);
            lastRefillTime = now;
        }
    }

    // Try consuming a token
    synchronized boolean allowRequest() {
        refill();

        if (tokens > 0) {
            tokens--;
            return true;
        }

        return false;
    }

    int getRemainingTokens() {
        return tokens;
    }
}

public class DistributedRateLimiter {

    // Hash table for client tracking
    private HashMap<String, TokenBucket> clients = new HashMap<>();

    private int MAX_REQUESTS = 1000;
    private double REFILL_RATE = 1000.0 / 3600.0; // tokens per second

    // Check rate limit
    public void checkRateLimit(String clientId) {

        clients.putIfAbsent(clientId,
                new TokenBucket(MAX_REQUESTS, REFILL_RATE));

        TokenBucket bucket = clients.get(clientId);

        if (bucket.allowRequest()) {

            System.out.println("Allowed (" +
                    bucket.getRemainingTokens() +
                    " requests remaining)");

        } else {

            System.out.println("Denied (0 requests remaining, try later)");
        }
    }

    // Status method
    public void getRateLimitStatus(String clientId) {

        TokenBucket bucket = clients.get(clientId);

        if (bucket == null) {
            System.out.println("Client not found");
            return;
        }

        int used = bucket.maxTokens - bucket.getRemainingTokens();

        System.out.println("Rate Limit Status:");
        System.out.println("Used: " + used);
        System.out.println("Limit: " + bucket.maxTokens);
    }

    public static void main(String[] args) {

        DistributedRateLimiter limiter =
                new DistributedRateLimiter();

        String client = "abc123";

        // Simulate API requests
        for (int i = 0; i < 5; i++) {
            limiter.checkRateLimit(client);
        }

        limiter.getRateLimitStatus(client);
    }
}
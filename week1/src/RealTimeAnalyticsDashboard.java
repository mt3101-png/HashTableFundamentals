import java.util.*;

class PageViewEvent {
    String url;
    String userId;
    String source;

    PageViewEvent(String url, String userId, String source) {
        this.url = url;
        this.userId = userId;
        this.source = source;
    }
}

public class RealTimeAnalyticsDashboard {

    // Page visit counts
    private HashMap<String, Integer> pageViews = new HashMap<>();

    // Unique visitors per page
    private HashMap<String, Set<String>> uniqueVisitors = new HashMap<>();

    // Traffic sources
    private HashMap<String, Integer> trafficSources = new HashMap<>();

    // Process incoming page view event
    public void processEvent(PageViewEvent event) {

        // Count page views
        pageViews.put(event.url,
                pageViews.getOrDefault(event.url, 0) + 1);

        // Track unique visitors
        uniqueVisitors.putIfAbsent(event.url, new HashSet<>());
        uniqueVisitors.get(event.url).add(event.userId);

        // Count traffic sources
        trafficSources.put(event.source,
                trafficSources.getOrDefault(event.source, 0) + 1);
    }

    // Get Top 10 Pages
    public List<Map.Entry<String, Integer>> getTopPages() {

        List<Map.Entry<String, Integer>> list =
                new ArrayList<>(pageViews.entrySet());

        list.sort((a, b) -> b.getValue() - a.getValue());

        return list.subList(0, Math.min(10, list.size()));
    }

    // Display dashboard
    public void getDashboard() {

        System.out.println("Top Pages:");

        List<Map.Entry<String, Integer>> topPages = getTopPages();

        int rank = 1;

        for (Map.Entry<String, Integer> entry : topPages) {

            String page = entry.getKey();
            int views = entry.getValue();
            int unique = uniqueVisitors.get(page).size();

            System.out.println(rank + ". " + page +
                    " - " + views + " views (" + unique + " unique)");

            rank++;
        }

        System.out.println("\nTraffic Sources:");

        int total = 0;
        for (int count : trafficSources.values()) {
            total += count;
        }

        for (String source : trafficSources.keySet()) {

            int count = trafficSources.get(source);

            double percent = (count * 100.0) / total;

            System.out.printf("%s: %.2f%%\n", source, percent);
        }
    }

    public static void main(String[] args) throws InterruptedException {

        RealTimeAnalyticsDashboard dashboard =
                new RealTimeAnalyticsDashboard();

        // Simulated events
        dashboard.processEvent(new PageViewEvent("/article/breaking-news", "user_123", "google"));
        dashboard.processEvent(new PageViewEvent("/article/breaking-news", "user_456", "facebook"));
        dashboard.processEvent(new PageViewEvent("/sports/championship", "user_789", "google"));
        dashboard.processEvent(new PageViewEvent("/sports/championship", "user_123", "direct"));
        dashboard.processEvent(new PageViewEvent("/article/breaking-news", "user_999", "google"));
        dashboard.processEvent(new PageViewEvent("/sports/championship", "user_888", "facebook"));

        // Simulate dashboard refresh every 5 seconds
        System.out.println("Updating dashboard...\n");
        dashboard.getDashboard();
    }
}
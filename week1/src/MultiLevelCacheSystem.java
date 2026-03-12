import java.util.*;

class VideoData {

    String videoId;
    String content;

    VideoData(String videoId, String content) {
        this.videoId = videoId;
        this.content = content;
    }
}

public class MultiLevelCacheSystem {

    // L1 cache (LRU)
    private LinkedHashMap<String, VideoData> L1 =
            new LinkedHashMap<>(10000, 0.75f, true) {
                protected boolean removeEldestEntry(Map.Entry<String, VideoData> eldest) {
                    return size() > 10000;
                }
            };

    // L2 cache
    private HashMap<String, VideoData> L2 = new HashMap<>();

    // L3 database (simulated)
    private HashMap<String, VideoData> database = new HashMap<>();

    // Access counts
    private HashMap<String, Integer> accessCount = new HashMap<>();

    // Statistics
    int L1Hits = 0;
    int L2Hits = 0;
    int L3Hits = 0;

    public MultiLevelCacheSystem() {

        // Simulate database videos
        for (int i = 1; i <= 5; i++) {

            String id = "video_" + i;

            database.put(id,
                    new VideoData(id, "VideoContent_" + i));
        }
    }

    public VideoData getVideo(String videoId) {

        long start = System.currentTimeMillis();

        // L1 lookup
        if (L1.containsKey(videoId)) {

            L1Hits++;

            System.out.println("L1 Cache HIT (0.5ms)");

            return L1.get(videoId);
        }

        System.out.println("L1 Cache MISS");

        // L2 lookup
        if (L2.containsKey(videoId)) {

            L2Hits++;

            System.out.println("L2 Cache HIT (5ms)");

            VideoData video = L2.get(videoId);

            // Promote to L1
            L1.put(videoId, video);

            System.out.println("Promoted to L1");

            return video;
        }

        System.out.println("L2 Cache MISS");

        // L3 database lookup
        if (database.containsKey(videoId)) {

            L3Hits++;

            System.out.println("L3 Database HIT (150ms)");

            VideoData video = database.get(videoId);

            L2.put(videoId, video);

            accessCount.put(videoId,
                    accessCount.getOrDefault(videoId, 0) + 1);

            return video;
        }

        System.out.println("Video not found");

        return null;
    }

    public void getStatistics() {

        int total = L1Hits + L2Hits + L3Hits;

        if (total == 0) {
            System.out.println("No requests processed.");
            return;
        }

        System.out.println("\nCache Statistics");

        System.out.println("L1 Hit Rate: " +
                (L1Hits * 100.0 / total) + "%");

        System.out.println("L2 Hit Rate: " +
                (L2Hits * 100.0 / total) + "%");

        System.out.println("L3 Hit Rate: " +
                (L3Hits * 100.0 / total) + "%");

        System.out.println("Overall Requests: " + total);
    }

    public static void main(String[] args) {

        MultiLevelCacheSystem cache =
                new MultiLevelCacheSystem();

        System.out.println("getVideo(video_1)");
        cache.getVideo("video_1");

        System.out.println("\nSecond request:");
        cache.getVideo("video_1");

        System.out.println("\nRequest another video:");
        cache.getVideo("video_3");

        cache.getStatistics();
    }
}
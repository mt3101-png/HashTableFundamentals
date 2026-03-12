import java.util.HashMap;

class DNSEntry {

    String ip;
    long expiry;

    DNSEntry(String ip, long ttl) {
        this.ip = ip;
        this.expiry = System.currentTimeMillis() + ttl;
    }
}

public class DNSCache {

    public static void main(String[] args) {

        HashMap<String, DNSEntry> dnsCache = new HashMap<>();

        dnsCache.put("google.com", new DNSEntry("8.8.8.8", 5000));

        DNSEntry entry = dnsCache.get("google.com");

        if (entry != null && entry.expiry > System.currentTimeMillis()) {

            System.out.println("IP Address: " + entry.ip);

        } else {

            System.out.println("Cache expired or domain not found");
        }
    }
}
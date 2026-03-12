import java.util.HashMap;
import java.util.Scanner;

public class UsernameChecker {

    public static void main(String[] args) {

        HashMap<String, Integer> userMap = new HashMap<>();
        HashMap<String, Integer> attemptCount = new HashMap<>();

        userMap.put("rajesh", 101);
        userMap.put("arun", 102);
        userMap.put("kiran", 103);

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter username: ");
        String username = sc.nextLine();

        if(userMap.containsKey(username)) {
            System.out.println("Username already taken");
        } else {
            System.out.println("Username available");
        }

        attemptCount.put(username, attemptCount.getOrDefault(username,0)+1);

        System.out.println("Attempt count: " + attemptCount.get(username));
    }
}
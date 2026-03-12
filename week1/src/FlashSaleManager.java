import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Scanner;

public class FlashSaleManager {

    public static void main(String[] args) {

        HashMap<Integer, Integer> stock = new HashMap<>();
        LinkedHashMap<Integer, String> waitingList = new LinkedHashMap<>();

        stock.put(101, 5);

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter product ID: ");
        int productId = sc.nextInt();

        if(stock.containsKey(productId)) {

            if(stock.get(productId) > 0) {

                stock.put(productId, stock.get(productId) - 1);
                System.out.println("Purchase Successful");

                System.out.println("Remaining stock: " + stock.get(productId));

            } else {

                System.out.println("Out of Stock");

                waitingList.put(1, "UserA");
                waitingList.put(2, "UserB");

                System.out.println("Users added to waiting list: " + waitingList);
            }

        } else {
            System.out.println("Product not found");
        }
    }
}
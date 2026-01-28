import java.util.*;

public class CustomerPurchaseHistory {

    public static void main(String[] args) {
        HashMap<Integer, HashSet<Integer>> purchaseMap = new HashMap<>();
        addPurchase(purchaseMap, 101, 1001);
        addPurchase(purchaseMap, 101, 1002);
        addPurchase(purchaseMap, 101, 1001);
        addPurchase(purchaseMap, 102, 1003);
        addPurchase(purchaseMap, 102, 1004);
        addPurchase(purchaseMap, 103, 1002);
        System.out.println("Customer Purchase History:");
        displayPurchases(purchaseMap);

        HashSet<Integer> allProducts = new HashSet<>();

        for (HashSet<Integer> products : purchaseMap.values()) {
            allProducts.addAll(products);
        }

        System.out.println("\nTotal unique products purchased: " + allProducts.size());
        System.out.println("Unique Product IDs: " + allProducts);
    }
    static void addPurchase(HashMap<Integer, HashSet<Integer>> map,
                            int customerId, int productId) {

        if (!map.containsKey(customerId)) {
            map.put(customerId, new HashSet<>());
        }
        map.get(customerId).add(productId);
    }

    static void displayPurchases(HashMap<Integer, HashSet<Integer>> map) {

        for (Map.Entry<Integer, HashSet<Integer>> entry : map.entrySet()) {
            System.out.println("Customer " + entry.getKey() +
                    " bought: " + entry.getValue());
        }
    }
}


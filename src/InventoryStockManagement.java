import java.util.*;
public class InventoryStockManagement {
    public static void main(String[] args) {

        int[] productIds = {101, 102, 103, 104};

        HashMap<Integer, Integer> stockMap = new HashMap<>();

        stockMap.put(101, 50);
        stockMap.put(102, 10);
        stockMap.put(103, 5);
        stockMap.put(104, 30);
        int soldProductId = 103;
        int soldQuantity = 3;

        if (stockMap.containsKey(soldProductId)) {
            int remainingStock = stockMap.get(soldProductId) - soldQuantity;
            stockMap.put(soldProductId, remainingStock);
        }
        System.out.println("Low-stock products:");
        for (int id : productIds) {
            if (stockMap.get(id) < 10) {
                System.out.println("Product ID: " + id +
                        ", Stock: " + stockMap.get(id));
            }
        }
        int totalStock = 0;
        for (int qty : stockMap.values()) {
            totalStock += qty;
        }
        System.out.println("\nTotal inventory count: " + totalStock);
    }
}


package vendingmachine.Entity;
import java.util.*;

public class Inventory {

    private final Map<Integer, Product> aisleToProductMap;
    private final Map<Integer, Integer> productIdToCountMap;
    private final Queue<Integer> availableAisles;

    public Inventory(int aisleCount) {
        availableAisles = new LinkedList<>();
        for (int i = 1; i <= aisleCount; i++)
            availableAisles.add(i);

        aisleToProductMap = new HashMap<>();
        productIdToCountMap = new HashMap<>();
    }

    public void addProduct(Product product) throws Exception {
        int productId = product.getId();
        int count = productIdToCountMap.getOrDefault(productId, 0);

        if (count == 0) {
            if (availableAisles.isEmpty())
                throw new Exception("Out of space!");
            aisleToProductMap.put(availableAisles.poll(), product);
        }

        productIdToCountMap.put(productId, count + 1);
    }

    public Product getProductAt(int aisleNumber) {
        return aisleToProductMap.get(aisleNumber);
    }

    public boolean checkIfProductAvailable(int productId) {
        int count = productIdToCountMap.getOrDefault(productId, 0);
        return count > 0;
    }

    public void deductProductCount(int aisleNumber) {
        int productId = aisleToProductMap.get(aisleNumber).getId();
        int updatedCount = productIdToCountMap.get(productId) - 1;

        if (updatedCount == 0) {
            productIdToCountMap.remove(productId);
            aisleToProductMap.remove(aisleNumber);
            availableAisles.add(aisleNumber);
        } else {
            productIdToCountMap.put(productId, updatedCount);
        }
    }
}


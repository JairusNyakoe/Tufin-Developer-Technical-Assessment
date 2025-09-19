import java.util.*;

public class Q2UniqueProduct {

    /**
     * Finds the first product in the array that occurs only once.
     */
    public static String firstUniqueProduct(String[] products) {
        Map<String, Integer> countMap = new LinkedHashMap<>();
        for (String p : products) {
            countMap.put(p, countMap.getOrDefault(p, 0) + 1);
        }
        for (String p : countMap.keySet()) {
            if (countMap.get(p) == 1) return p;
        }
        return null;
    }

    public static void main(String[] args) {
        String[] products = {"Apple", "Computer", "Apple", "Bag"};
        System.out.println("Result: " + firstUniqueProduct(products));
        // Expected: Computer
    }
}

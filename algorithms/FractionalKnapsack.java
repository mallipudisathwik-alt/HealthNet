package algorithms;

/**
 * Fractional Knapsack using Greedy Approach.
 *
 * Problem: Given items each with a weight and value,
 * determine the maximum value that can be carried. Items CAN be divided.
 *
 * Approach: Sort by value/weight ratio descending, take as much as possible.
 *
 * Time Complexity: O(n log n) for sorting, O(n) for selection.
 * Space Complexity: O(1)
 */
public class FractionalKnapsack {

    public static class Item {
        public String name;
        public int weight;
        public int value;

        public Item(String name, int weight, int value) {
            this.name = name;
            this.weight = weight;
            this.value = value;
        }
    }

    /**
     * Allocates divisible resources using greedy approach.
     * Returns formatted result with fractions taken and total value.
     */
    public static String allocate(Item[] items, int n, int capacity) {
        // Sort by value/weight ratio descending (bubble sort - O(n^2))
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                double r1 = (double) items[j].value / items[j].weight;
                double r2 = (double) items[j + 1].value / items[j + 1].weight;
                if (r1 < r2) {
                    Item t = items[j]; items[j] = items[j + 1]; items[j + 1] = t;
                }
            }
        }

        StringBuilder result = new StringBuilder();
        result.append("Capacity: ").append(capacity).append("\n");

        double totalValue = 0;
        int remaining = capacity;

        for (int i = 0; i < n; i++) {
            if (remaining == 0) break;
            if (items[i].weight <= remaining) {
                // Take full item
                totalValue += items[i].value;
                remaining -= items[i].weight;
                result.append("  - ").append(items[i].name)
                       .append(": 100% (Value: ").append(items[i].value).append(")\n");
            } else {
                // Take fraction
                double fraction = (double) remaining / items[i].weight;
                double takenValue = items[i].value * fraction;
                totalValue += takenValue;
                result.append("  - ").append(items[i].name)
                       .append(": ").append(String.format("%.1f%%", fraction * 100))
                       .append(" (Value: ").append(String.format("%.2f", takenValue)).append(")\n");
                remaining = 0;
            }
        }

        result.append("Total Value Achieved: ").append(String.format("%.2f", totalValue)).append("\n");
        return result.toString();
    }
}

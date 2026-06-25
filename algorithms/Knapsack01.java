package algorithms;

/**
 * 0/1 Knapsack using Dynamic Programming.
 *
 * Problem: Given items each with a weight and value,
 * determine the maximum value that can be carried in a knapsack
 * of given capacity. Items cannot be divided.
 *
 * Time Complexity: O(n * W) where n = number of items, W = capacity.
 * Space Complexity: O(n * W) for DP table.
 */
public class Knapsack01 {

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
     * Solves 0/1 Knapsack problem.
     * Returns formatted result string with selected items and total value.
     */
    public static String allocate(Item[] items, int n, int capacity) {
        int[][] dp = new int[n + 1][capacity + 1];

        // Build DP table
        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {
                if (i == 0 || w == 0)
                    dp[i][w] = 0;
                else if (items[i - 1].weight <= w)
                    dp[i][w] = Math.max(items[i - 1].value + dp[i - 1][w - items[i - 1].weight],
                            dp[i - 1][w]);
                else
                    dp[i][w] = dp[i - 1][w];
            }
        }

        // Trace back to find selected items
        StringBuilder selected = new StringBuilder();
        int w = capacity;
        int totalValue = dp[n][capacity];
        for (int i = n; i > 0; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                selected.append("  - ").append(items[i - 1].name)
                        .append(" (Weight: ").append(items[i - 1].weight)
                        .append(", Value: ").append(items[i - 1].value).append(")\n");
                w -= items[i - 1].weight;
            }
        }

        StringBuilder result = new StringBuilder();
        result.append("Capacity: ").append(capacity).append("\n");
        result.append("Selected Items:\n").append(selected);
        result.append("Total Value: ").append(totalValue).append("\n");
        return result.toString();
    }
}

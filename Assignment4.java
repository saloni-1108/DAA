public class Assignment4 {
    public static int knapsack(int[] value, int[] weight, int capacity, int n) {
        int[][] dp = new int[n + 1][capacity + 1];

        // Build table dp[][] in bottom-up manner
        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {
                if (i == 0 || w == 0)
                    dp[i][w] = 0;
                else if (weight[i - 1] <= w)
                    dp[i][w] = Math.max(value[i - 1] + dp[i - 1][w - weight[i - 1]], dp[i - 1][w]);
                else
                    dp[i][w] = dp[i - 1][w];
            }
        }

        return dp[n][capacity]; // Maximum value
    }

    public static void main(String[] args) {
        int[] value = {40, 100, 50, 60};
        int[] weight = {20, 10, 40, 30};
        int capacity = 60;
        int n = value.length;

        int maxValue = knapsack(value, weight, capacity, n);
        System.out.println("Maximum value in 0/1 Knapsack = " + maxValue);
    }
}

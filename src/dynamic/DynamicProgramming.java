package dynamic;

public class DynamicProgramming {

    // 0/1 Knapsack Algorithm
    public int knapsack(int capacity,
                        int[] weight,
                        int[] profit,
                        int numberOfItems) {

        int[][] dp = new int[numberOfItems + 1][capacity + 1];

        for (int i = 0; i <= numberOfItems; i++) {

            for (int j = 0; j <= capacity; j++) {

                if (i == 0 || j == 0) {

                    dp[i][j] = 0;

                }

                else if (weight[i - 1] <= j) {

                    dp[i][j] = Math.max(
                            profit[i - 1]
                                    + dp[i - 1][j - weight[i - 1]],
                            dp[i - 1][j]);

                }

                else {

                    dp[i][j] = dp[i - 1][j];

                }

            }

        }

        return dp[numberOfItems][capacity];

    }

    // Display DP Table
    public void displayTable(int capacity,
                             int[] weight,
                             int[] profit,
                             int numberOfItems) {

        int[][] dp = new int[numberOfItems + 1][capacity + 1];

        for (int i = 0; i <= numberOfItems; i++) {

            for (int j = 0; j <= capacity; j++) {

                if (i == 0 || j == 0) {

                    dp[i][j] = 0;

                }

                else if (weight[i - 1] <= j) {

                    dp[i][j] = Math.max(
                            profit[i - 1]
                                    + dp[i - 1][j - weight[i - 1]],
                            dp[i - 1][j]);

                }

                else {

                    dp[i][j] = dp[i - 1][j];

                }

            }

        }

        System.out.println("\n========== DYNAMIC PROGRAMMING TABLE ==========");

        for (int i = 0; i <= numberOfItems; i++) {

            for (int j = 0; j <= capacity; j++) {

                System.out.print(dp[i][j] + "\t");

            }

            System.out.println();

        }

    }

    // Demo
    public void demo() {

        int[] weight = {2, 3, 4, 5};

        int[] profit = {3, 4, 5, 6};

        int capacity = 5;

        int maxProfit = knapsack(capacity,
                                 weight,
                                 profit,
                                 weight.length);

        System.out.println("\n========== KNAPSACK RESULT ==========");

        System.out.println("Maximum Profit : " + maxProfit);

        displayTable(capacity,
                     weight,
                     profit,
                     weight.length);

    }

}
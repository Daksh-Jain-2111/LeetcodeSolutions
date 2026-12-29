import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] edge : edges) {
            prereq[edge[1]] |= (1 << edge[0]);
        }

        int totalMasks = 1 << n;
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {
            if (dp[mask] == -1) continue;

            int pos = Integer.bitCount(mask) + 1;
            int currProfit = dp[mask];

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0 && (mask & prereq[i]) == prereq[i]) {
                    int nextMask = mask | (1 << i);
                    int newProfit = currProfit + score[i] * pos;
                    if (newProfit > dp[nextMask]) {
                        dp[nextMask] = newProfit;
                    }
                }
            }
        }

        return dp[totalMasks - 1];
    }
}

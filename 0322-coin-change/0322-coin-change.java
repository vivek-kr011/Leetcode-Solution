class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        
        for (int coin : coins) { // // ek-ek karke new coin try karo
            for (int j = coin; j <= amount; j++) { // left-to-right means same coin reuse hoga
                dp[j] = Math.min(dp[j], 1 + dp[j - coin]);  // coin skip vs. use coin
            }
        }

        return dp[amount] > amount ? -1 : dp[amount];
    }
}
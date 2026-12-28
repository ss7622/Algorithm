class Solution {
    public int coinChange(int[] coins, int amount) {
        int dp[] = new int[amount+1];

        for(int i=0;i<=amount;i++){
            dp[i] = Integer.MAX_VALUE - 10000000;
        }

        for(int i=0;i<coins.length;i++){
            if(coins[i] <= amount){
                dp[coins[i]] = 1;
            }
        }
        dp[0] = 0;


        for(int i=1;i<=amount;i++){
            for(int j=0;j<coins.length;j++){
                if(i - coins[j] <= 0) continue;
                dp[i] = Math.min(dp[i], dp[i - coins[j]] + 1);
            }
        }

        if(dp[amount] == Integer.MAX_VALUE-10000000) return -1;

        return dp[amount];
    }
}


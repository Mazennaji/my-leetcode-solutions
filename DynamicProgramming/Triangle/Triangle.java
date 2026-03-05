class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();

        int[] dp = new int[n];

        dp[0] = triangle.get(0).get(0);

        for (int i = 1; i < n; i++) {
            List<Integer> row = triangle.get(i);

            dp[i] = dp[i - 1] + row.get(i);

            for (int j = i - 1; j > 0; j--) {
                dp[j] = Math.min(dp[j - 1], dp[j]) + row.get(j);
            }

            dp[0] = dp[0] + row.get(0);
        }

        int min = dp[0];
        for (int val : dp) {
            min = Math.min(min, val);
        }

        return min;
    }
}
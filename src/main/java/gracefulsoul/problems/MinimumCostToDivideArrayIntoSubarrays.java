package gracefulsoul.problems;

import java.util.Arrays;

public class MinimumCostToDivideArrayIntoSubarrays {

	// https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/submissions/2219669035/
	public static void main(String[] args) {
		MinimumCostToDivideArrayIntoSubarrays test = new MinimumCostToDivideArrayIntoSubarrays();
		System.out.println(test.minimumCost(new int[] { 3, 1, 4 }, new int[] { 4, 6, 6 }, 1));
		System.out.println(test.minimumCost(new int[] { 4, 8, 5, 1, 14, 2, 2, 12, 1 },
				new int[] { 7, 2, 8, 4, 2, 2, 1, 1, 2 }, 7));
	}

	public long minimumCost(int[] nums, int[] cost, int k) {
		int length = nums.length;
		long[] sums = new long[length + 1];
		long[] costs = new long[length + 1];
		for (int i = 0; i < length; i++) {
			sums[i + 1] = sums[i] + nums[i];
			costs[i + 1] = costs[i] + cost[i];
		}
		long[] dp = new long[length + 1];
		Arrays.fill(dp, Long.MAX_VALUE);
		dp[0] = 0;
		for (int i = 0; i < length; i++) {
			long base = dp[i] + k * (costs[length] - costs[i]);
			for (int j = i + 1; j <= length; j++) {
				long candidate = base + sums[j] * (costs[j] - costs[i]);
				dp[j] = Math.min(dp[j], candidate);
			}
		}
		return dp[length];
	}

}

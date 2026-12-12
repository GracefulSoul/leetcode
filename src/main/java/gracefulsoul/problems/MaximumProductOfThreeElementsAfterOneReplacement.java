package gracefulsoul.problems;

public class MaximumProductOfThreeElementsAfterOneReplacement {

	// https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/submissions/2215101954/
	public static void main(String[] args) {
		MaximumProductOfThreeElementsAfterOneReplacement test = new MaximumProductOfThreeElementsAfterOneReplacement();
		System.out.println(test.maxProduct(new int[] { -5, 7, 0 }));
		System.out.println(test.maxProduct(new int[] { -4, -2, -1, -3 }));
		System.out.println(test.maxProduct(new int[] { 0, 10, 0 }));
	}

	public long maxProduct(int[] nums) {
		long a = 0;
		long b = 0;
		for (int num : nums) {
			num = Math.abs(num);
			if (a < num) {
				b = a;
				a = num;
			} else if (b < num) {
				b = num;
			}
		}
		return (a * b) * 100000;
	}

}

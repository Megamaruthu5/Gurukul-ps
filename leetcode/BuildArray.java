
package leetcode;

public class BuildArray {

    public static void main(String[] args) {

        int[] nums = {1, 2, 0, 4, 3};

        Solution sol = new Solution();

        int[] ans = sol.buildArray(nums);

        System.out.println("Result:");

        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i] + " ");
        }
    }
}

class Solution {
    public int[] buildArray(int[] nums) {

        int[] ans = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            ans[i] = nums[nums[i]];
        }

        return ans;
    }
}

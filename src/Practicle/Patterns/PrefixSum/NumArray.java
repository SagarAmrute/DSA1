package Practicle.Patterns.PrefixSum;

import java.util.Arrays;

public class NumArray {
    private int[] nums;
    static void main() {

        int[] nums = {-2, 0, 3, -5, 2, -1};

        NumArray nm = new NumArray(nums);

        System.out.println(nm.sumRange(1, 3));
    }
    NumArray(int[] nums) {
        this.nums = nums;
        numArray(nums);
    }

    public static void numArray(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            nums[i] = nums[i] + nums[i - 1];
        }
    }

    public int sumRange(int left, int right) {
        if (left == 0) {
            return nums[right];
        }
      return nums[right] - nums[left - 1];
    }
}





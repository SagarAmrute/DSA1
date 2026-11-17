package Practicle.Basic;

public class Singlenum {
    public static int singleNumber(int[] nums) {
        int res = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            int j ;
            for (j = 0; j < nums.length; j++) {
                if (nums[i] == nums[j] && i != j) {
                    break;
                }
            }
            if(j==nums.length){
                return nums[i];
            }
        }
        return res;
    }

    static void main() {
        int[] nums = {1,9, 2, 1, 2, 3, 3};
        System.out.println(singleNumber(nums));
    }
}

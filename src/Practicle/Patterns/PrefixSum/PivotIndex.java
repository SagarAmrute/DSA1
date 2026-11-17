package Practicle.Patterns.PrefixSum;


import java.lang.reflect.Array;
import java.util.Arrays;

public class PivotIndex {
    static void main() {
        int[] arr = {1,2,3,4,5};
        System.out.println(pivotIndex(arr));
    }

    public static int pivotIndex(int[] nums) {
        int [] left = nums.clone();
        int []right = nums.clone();
        for(int i = 1;i<left.length;i++){
            left[i] += left[i-1];
        }
        for(int i = right.length-2;i >= 0;i--){
            right [i] += right[i+1];
        }
        System.out.println(Arrays.toString(left));
        System.out.println(Arrays.toString(right));
//        for(int i = 0 ; i<nums.length;i++){
//            if(left[i] == right[i]){
//                return i;
//            }
//        }
       return -1;
 }
//        int[] left = new int[nums.length];
//        int[] right = new int[nums.length];
//        left[0] = nums[0];
//        right[right.length - 1] = nums[nums.length - 1];
//        for (int i = 1; i < left.length; i++) {
//            left[i] = nums[i ] + left[i-1];
//        }
//        for (int i = right.length - 2; i >= 0; i--) {
//            right[i] += right[i + 1];
//        }
//        System.out.println(Arrays.toString(left));
//        System.out.println(Arrays.toString(right));
//
//        for (int i = 0; i < nums.length; i++) {
//            if (left[i] == right[i]) {
//                return i;
//            }
//        }
//        return -1;
//    }
 }

package Practicle.Basic;

import java.util.HashMap;
import java.util.Map;

public class Largest {
    static void main() {
        int arr[] = {1, 3, 2, 9, 19, 4, 0, 12, 15};
        int[] nums = {1, 2, 3, 1, 2, 3};
        int k = 2;
        System.out.println(containsNearbyDuplicate(nums, k));
    }

//    static int largest(int[] arr) {
//        int largest = 0;
//        int oldLargest = 0;
//        int j = arr.length - 1;
//        int i = 0;
//        while (i < j) {
//            if (arr[i] > arr[j]) {
//                System.out.println(oldLargest);
//                largest = arr[i];
//                j--;
//            } else {
//                largest = arr[j];
//                i++;
//            }
//
//        }
//
//        return largest;
//    }


    public static boolean containsNearbyDuplicate(int[] nums, int k) {
//        for (int i = 0; i < nums.length-1; i++) {
//            for (int j = i+1; j < nums.length; j++) {
//                if((nums[i] == nums[j])&&Math.abs(i-j)<= k){
//                    return true;
//                }
//            }
//        }
//        return false;
//    }


        Map<Integer, Integer> myMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (myMap.containsKey(nums[i])) {
                if(i - myMap.get(nums[i])<= k){
                    return true;
                }
            }
            myMap.put(nums[i],i);
        }
        return false;
    }
}

package Practicle.Basic;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class SetMismathch {

    static void main() {
        int [] arr = {1,1,2,3,5};
        System.out.println(Arrays.toString(findErrorNums(arr)));;
    }
        public static int[] findErrorNums(int[] nums) {
            Set<Integer> set = new HashSet<>();

            int duplicate = 0;
            for(int num : nums){
                if(!set.add(num)){
                    duplicate = num;
                }
            }

            int missing = 0;
//            for(int i = 1; i<=nums.length; i++){
//                if(!set.contains(i)){
//                    missing = i;
//                    break;
//                }
//            }
            for (int i = 0; i < nums.length; i++) {
                if(!set.contains(i)){
                    missing = i;
                    break;
                }
            }
            return new int [] {duplicate,missing};
        }

}

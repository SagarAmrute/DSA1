package Practicle.Basic;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Twosum {
    static void main() {
        int [] arr = {1,2,3,4,55,77,55};
        int target = 7;

        System.out.println(Arrays.toString(twoSum(arr,target)));
    }

        public static int [] twoSum(int [] nums , int target){
        Map<Integer,Integer>myMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            if(myMap.containsKey(target-nums[i])){
                return new int[]{myMap.get(target-nums[i]),i};
            }
            myMap.put(nums[i],i);
        }
        return new int[0];
    }

}

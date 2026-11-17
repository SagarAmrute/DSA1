package Practicle.Basic;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Find_duplicates {
    static void main() {
        int target = 11;
        int [] arr = {1,2,3,4,55,77,55,99,99,99,6,9,6,6,4,5,3,7,12,12,8};
        //usingMap(arr);
        System.out.println(Arrays.toString(twoSum(arr,target)));;
    }
    static void duplicates(int arr []){
        int [] temp = new int[101];
        int j = 0;
        for (int i = 0; i < arr.length; i++) {
            temp[arr[i]]++;
        }
         while (j<temp.length)  {
             if(temp[j]>1){
                 System.out.println(j);
             }
             j++;
        }
    }

    static void usingMap(int arr []){
        Map<Integer,Integer> myMap = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if(myMap.containsKey(arr[i])){
                myMap.put(arr[i],myMap.getOrDefault(arr[i],0)+1);
            }
            else {
                myMap.put(arr[i],1);
            }
        }
        System.out.println(myMap.size());

        for (int j = 0; j < myMap.size() ; j++) {
            if (myMap.get(j)>1){
                System.out.println(myMap.get(j));
            }


        }

    }
    public static int [] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length-1; i++) {
            for (int j = i+1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int []  {i,j};
                }
            }
        }
        return new int []{-1,-1};
    }
}



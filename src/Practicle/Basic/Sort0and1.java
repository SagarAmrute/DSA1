package Practicle.Basic;

import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

public class Sort0and1 {
    static void main() {
        int [] arr = {0, 1, 0, 1, 0, 0, 1, 1, 1, 0};
        int [] nums = {2,7,11,15};
        int target = 9;
twosum(nums,target);
//        Arrays.sort(arr);
//        System.out.println(Arrays.toString(arr));
    }

    public static void twosum (int [] arr,int target){
        for (int i = 0; i < arr.length-1; i++) {
           int element =  target - arr[i];
            for (int j = 0; j < arr.length; j++) {
                if(i!=j && element== arr[j] ){
                    System.out.println( arr[i]+" "+arr[j]);
                    return;
                }
            }
        }
    }
}

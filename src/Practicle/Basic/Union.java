package Practicle.Basic;

import java.util.ArrayList;
//TIME COMPLEXITY IS N^2
public class Union {
    public static void inte(int[] arr1, int[] arr2) {
        ArrayList<Integer> al = new ArrayList<>();
        for (int i = 0; i < arr1.length; i++) {
            if(!al.contains(arr1[i])){
                al.add(arr1[i]);
            }
        }
        for (int j = 0; j < arr2.length; j++) {
            if(!al.contains(arr2[j])){
                al.add(arr2[j]);
            }
        }

        for(int x:al){
            System.out.print(x+" ");
            }

        }


    static void main() {
        int arr1 [] = {1,2,3,4,5};
        int arr2 []  = {1,3,4,5,6,7};
        inte(arr1,arr2);
    }
}

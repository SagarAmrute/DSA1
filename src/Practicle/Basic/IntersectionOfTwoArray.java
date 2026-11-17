package Practicle.Basic;

import java.util.ArrayList;

public class IntersectionOfTwoArray {

    public static void inte(int[] arr1, int[] arr2) {
        ArrayList<Integer> al = new ArrayList<>();
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr2.length; j++) {
                if (arr1[i] == arr2[j]) {
//                    if(al.contains(arr1[i])){
//                        break;
//                    }
//                    else {
//                        al.add(arr1[i]);
//                        break;
//                    }


                    if(!al.contains(arr1[i])){
                        al.add(arr1[i]);
                    }
                    break;

                }
            }
        }
        int resul [] = new int[al.size()];
        int i = 0;
        System.out.print("intersection of Array:");
        for (int x : al){
            resul [i] = x;
            System.out.print(resul[i]+" ");
            i++;
        }
    }

    static void main() {
        int arr1 [] = {1,2,5,5,5,2,3,1};
        int arr2 []  = {1,3,4,2,2,5,};
        inte(arr1,arr2);
    }
}


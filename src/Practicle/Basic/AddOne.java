package Practicle.Basic;

import java.util.Arrays;

public class AddOne {
    static void main() {
int arr [] = {9,9,9};
        System.out.println(Arrays.toString(arr));

    }
    public static int[] plusOne(int[] digits) {
        for(int i = digits.length -1 ; i >=0;i-- ){
            if(digits[digits.length-1] != 9){
                digits [digits.length-1]++;
                return digits;
            }
            else if(digits[i] == 9){
                digits[i] = 0;
                int [] arr = new int [digits.length+1];
                arr[0] = 1;
                for(int j = 1; j < arr.length; j++){
                    arr[j] = digits[j-1];
                }
                return arr;
            }
        }
        return digits;
    }
}

package Practicle.Basic;

public class SwapAlternate {
    static void main() {
        int [] arr = {39,2,6,7,9,4,5};
        int i = 0;
        for (int j = 1; j < arr.length; j++) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            j++;
            i+=2;
        }
        for(int x:arr){
            System.out.print(x+" ");
        }
    }

}

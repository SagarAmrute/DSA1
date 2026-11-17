package Practicle.Basic;

public class SwapByTwo {
    static void main() {
        int [] arr = {1,2,3,4,5};

        for (int j = 0; j < arr.length-2; j++) {
            int temp = arr[j];
            arr[j] = arr[j+2];
            arr[j+2] = temp;
        }
        for(int x:arr){
            System.out.print(x+" ");
        }
    }

}

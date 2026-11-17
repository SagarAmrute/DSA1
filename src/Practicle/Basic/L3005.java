package Practicle.Basic;

public class L3005 {
    public static int maxFr(int[] arr) {
        int[] fre = new int[101];
        int max = 0;
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            fre[arr[i]]++;
            if (fre[arr[i]] > max) {
                max = fre[arr[i]];
            }
        }

            for(int num:fre){
                if(num==max){
                    sum = sum + max;
                }
        }
        return sum;
    }
    static void main() {
        int [] arr = {1,1,1,3,3,4,5,5,5};
        System.out.println(maxFr(arr));;
    }
}


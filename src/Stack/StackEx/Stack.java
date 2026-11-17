package Stack.StackEx;
//STACK IMPLEMENTATION  USING AN ARRAY
public class Stack {
    private int [] arr ;
    private int tos;
    private int size;

     public Stack (int size) {
         arr = new int [size];
         this .size = size;
         tos = -1;
     }
     public void push(int x){
         if(tos == size-1){
             System.out.println("stack overflow");
             return;
         }
//         tos++;
//         arr[tos] = x;
         arr[++tos] = x;
     }
    public int  pop () {
        if (tos == -1) {
            System.out.println("stack underflow");
            return -1;
        }
//         int x = arr[tos];
//         tos--;
//         return x;
        return arr[tos--];
    }
        public int  peek (){
            if(tos == -1){
                System.out.println("stack underflow");
                return -1;
            }
            return arr[tos];
        }
     }


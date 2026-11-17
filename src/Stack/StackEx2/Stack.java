package Stack.StackEx2;
//STACK IMPLEMENTATION USING LIST
import java.util.ArrayList;
import java.util.List;

public class Stack {
    private List<Integer> list ;
    private int tos;


     public Stack() {
         list = new ArrayList<>();
         tos = -1;
     }
     public void push(int x){
     tos++;
         list.add(x);
     }
    public int  pop() {
        if (tos == -1) {
            StackException ex = new StackException("Stack underflow");
            throw ex;
        }
        int x = list.remove(tos);
        tos--;
        return x;
       // return arr[tos--];
    }
        public int  peek (){
            if(tos == -1){
                StackException ex = new StackException("Stack underflow");
                throw ex;
            }
            return list.get(tos);
        }
     }


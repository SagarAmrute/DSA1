package Stack.StackEx2;

  public class UseStack {
    static void main() {
        Stack stack = new Stack();
        int x = 10 ;

        try {
            for (int i = 1; i <=6; i++) {
                 stack.push(x);
                System.out.println("pop element :" + x);
                x += 10;
            }
        }
        catch (StackException ex){
            System.out.println(ex.getMessage());
        }
        System.out.println("top ele:"+ stack.peek());
try{
    for(int i = 1; i<=6;i++){
        x = stack.pop();
        System.out.println("popped ele:" + x);
    }
}
catch (StackException ex){
    System.out.println(ex.getMessage());
}
    }
}

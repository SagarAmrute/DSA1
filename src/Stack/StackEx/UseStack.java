package Stack.StackEx;

public class UseStack {
    static void main() {
        Stack stack = new Stack(5);
        int x = 10 ;
        for (int i = 1; i <=8; i++) {
            stack.push(x);
            System.out.println("pushed:"+x);
            x+=10;
        }
        System.out.println("top ele:"+ stack.peek());

        for (int i = 1; i <=6; i++) {
            x = stack.pop();
            System.out.println("pop element :" + x);
        }
    }
}

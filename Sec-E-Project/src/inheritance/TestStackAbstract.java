package inheritance;

public class TestStackAbstract {
    public static void main(String[] args) {
        StackAbstractClass stack[] = new StackUsingArray[2];
        stack[0] = new StackUsingArray();// creater 1st object
        stack[0].push(10);
        stack[0].display();
        stack[0].push(20);
        stack[0].display();

        stack[1] = new StackUsingArray();// create another object
        stack[1].push(5);
        stack[1].display();
        stack[1].push(6);
        stack[1].display();

        Stack.push(1);
        Stack.push(2);
        Stack.push(3);
        Stack.displayStack();
    }
}

package finalclass;

public class TestFinalStack {
    public static void main(String[] args) {
        Stack.push(1);
        Stack.display();
        Stack.push(2);
        Stack.display();
        Stack.push(3);
        Stack.display();
        Stack.push(4);
        Stack.display();
        Stack.push(5);
        Stack.display();
        Stack.push(15);// report stack overflow
        Stack.pop();
        Stack.display();
        Stack.pop();
        Stack.display();
        Stack.pop();
        Stack.display();
        Stack.pop();
        Stack.display();
        Stack.pop();
        Stack.display();
        Stack.pop();// This will report Underflow

    }
}

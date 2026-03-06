package inheritance;

public class TestFinalClass {
    public static void main(String[] args) {
        Stack.push(10);
        Stack.push(20);
        Stack.push(30);
        Stack.push(40);
        Stack.push(50);
        Stack.displayStack();
        int popItem = Stack.pop();
        Stack.displayStack();
        popItem = Stack.pop();
        Stack.displayStack();
        popItem = Stack.pop();
        Stack.displayStack();
        popItem = Stack.pop();
        Stack.displayStack();
        popItem = Stack.pop();
        Stack.displayStack();
        popItem = Stack.pop();
        Stack.displayStack();
        popItem = Stack.pop();
        Stack.displayStack();
    }
}

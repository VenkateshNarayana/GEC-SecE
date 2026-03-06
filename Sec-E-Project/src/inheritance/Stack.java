package inheritance;

public final class Stack {
    // only class variable and class methods
    private static final int MAX = 10;
    private static int stack[] = new int[MAX];
    private static int top = -1;

    // stack methods - push, pop, peek, isEmpty, displayStack
    public static boolean isEmpty() {
        return (top == -1);
    }

    public static boolean isFull() {
        return (top == MAX - 1);
    }

    public static void push(int data) {
        if (!isFull()) {
            stack[++top] = data;
        } else {
            System.out.println("Cannot add elements since Stack is FULL!!!");
        }
    }

    public static int pop() {
        if (!isEmpty()) {
            int popItem = stack[top--];
            return popItem;
        } else {
            System.out.println("Cannot pop elements since Stack is empty!!!");
            return -1;
        }
    }

    public static int peek() {
        return stack[top];
    }

    public static void displayStack() {
        System.out.printf("\nMyStack(Size:%d,Current:%d):[", MAX, top);
        for (int i = top; i >= 0; i--) {
            System.out.printf(stack[i] + " ");
        }
        System.out.println("]");
    }
}

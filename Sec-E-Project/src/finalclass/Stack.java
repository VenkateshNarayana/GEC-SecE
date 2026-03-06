package finalclass;

public final class Stack {
    // final class has only class variable and class methods
    // which are created using static keyword
    private final static byte MAX = 5;
    private static int stack[] = new int[MAX];
    private static byte top = -1;

    // operations - push,pop,peek,isEmpty,isFull,display
    public static boolean isEmpty() {
        return (top == -1);
    }

    public static boolean isFull() {
        return (top == MAX - 1);
    }

    public static void push(int value) {
        if (!isFull()) {
            stack[++top] = value; // push to the incremented index
        } else {
            System.out.printf("\nSTACK OVERFLOW!!!!...cannot push..");
        }
        return;
    }

    public static int pop() {
        if (!isEmpty()) {
            int popItem = stack[top--];
            return popItem;
        } else {
            System.out.printf("\nSTACK UNDERFLOW..cannot pop.");
            return -1;
        }
    }

    public static int peek() {
        if (!isEmpty()) {
            return stack[top];
        } else {
            System.out.printf("\nSTACK UNDERFLOW..cannot pop.");
            return -1;
        }
    }

    public static void display() {
        System.out.printf("\nMyStack(CAPACITY:%d,CURRENT INDEX:%d)[", MAX, top);
        for (int i = top; i >= 0; i--) {
            System.out.printf("%d ", stack[i]);
        }
        System.out.printf("]");
    }
}

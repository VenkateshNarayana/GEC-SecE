package inheritance;

public class StackUsingArray extends StackAbstractClass {
    // Stack using instance variable and methods
    private final byte MAX = 5;
    private int stack[] = new int[MAX];
    private byte top = -1;

    // operations - push,pop,peek,isEmpty,isFull,display
    public boolean isEmpty() {
        return (top == -1);
    }

    public boolean isFull() {
        return (top == MAX - 1);
    }

    public void push(int value) {
        if (!isFull()) {
            stack[++top] = value; // push to the incremented index
        } else {
            System.out.printf("\nSTACK OVERFLOW!!!!...cannot push..");
        }
        return;
    }

    public int pop() {
        if (!isEmpty()) {
            int popItem = stack[top--];
            return popItem;
        } else {
            System.out.printf("\nSTACK UNDERFLOW..cannot pop.");
            return -1;
        }
    }

    public int peek() {
        if (!isEmpty()) {
            return stack[top];
        } else {
            System.out.printf("\nSTACK UNDERFLOW..cannot pop.");
            return -1;
        }
    }

    public void display() {
        System.out.printf("\nMyStack(CAPACITY:%d,CURRENT INDEX:%d)[", MAX, top);
        for (int i = top; i >= 0; i--) {
            System.out.printf("%d ", stack[i]);
        }
        System.out.printf("]");
    }
}

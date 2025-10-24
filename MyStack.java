import java.util.Arrays;
import java.util.EmptyStackException;

public class MyStack<F> {
    private static final int DEFAULT_CAPACITY = 2;
    private int top;
    private F[] stack;

    public MyStack() {
        this(DEFAULT_CAPACITY);
    }

    public MyStack(int initialCapacity) {
        top = 0;
        stack = (F[]) new Object[initialCapacity];
    }

    public void push(F element) {
        if (size() == stack.length)
            expand();
        stack[top++] = element;
    }

    private void expand() {
        stack = Arrays.copyOf(stack, stack.length * 2);
    }

    public F pop() {
        if (isEmpty())
            throw new EmptyStackException();
        top--;
        F removed = stack[top];
        stack[top] = null;
        return removed;
    }

    public F peek() {
        if (isEmpty())
            throw new EmptyStackException();
        return stack[top - 1];
    }

    public void display() {
        if (isEmpty())
            throw new EmptyStackException();
        System.out.println("Stack contents:");
        for (int i = 0; i < top; i++)
            System.out.println(stack[i]);
    }

    public boolean isEmpty() {
        return top == 0;
    }

    public int size() {
        return top;
    }
}

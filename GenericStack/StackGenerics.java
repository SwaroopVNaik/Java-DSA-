
package GenericStack;

public class StackGenerics<T> {

    private int top = -1;
    private final Object[] values;

    public StackGenerics(int sizeOfStack) {

        if (sizeOfStack <= 0) {
            System.out.println("Stack Size must be greater then zero");
        }

        this.values = new Object[sizeOfStack];
    }

    // push()
    public void push(T value) {

        if (top == values.length - 1) {
            System.out.println("Stack is Full");
            return;
        }

        values[++top] = value;
    }

    // peek()
    @SuppressWarnings("unchecked")
    public T peek() {

        if (top == -1) {
            System.out.println("Stack is Empty");
            return null;
        }

        return (T) values[top];
    }

    // pop()
    @SuppressWarnings("unchecked")
    public T pop() {

        if (top == -1) {
            System.out.println("Stack is Empty");
            return null;
        }

        T value = (T) values[top];

        values[top--] = null;

        return value;
    }

    // isEmpty()
    public boolean isEmpty() {
        return top == -1;
    }

    // isFull()
    public boolean isFull() {
        return top == values.length - 1;
    }

    // size()
    public int size() {
        return top + 1;
    }

    // display()
    public void display() {

        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return;
        }

        for (int i = top; i >= 0; i--) {
            System.out.println(values[i]);
        }
    }
}

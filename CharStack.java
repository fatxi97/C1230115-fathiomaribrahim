import java.util.Arrays;
import java.util.EmptyStackException;

public class CharStack {

    private int sizeCount;
    private char[] stackArray;

    // Parametrized
    public CharStack(int capacity) {
        sizeCount = 0;
        stackArray = new char[capacity];
    }

    // size method
    public int size() {
        return sizeCount;
    }

    // push method
    public void push(char element) {
        if (size() == stackArray.length)
            expand();
        stackArray[sizeCount] = element;
        sizeCount++;
    }

    // pop method
    public char pop() {
        if (isEmpty())
            throw new EmptyStackException();
        else {
            char item = stackArray[--sizeCount];
            stackArray[sizeCount] = 0;  // default char value
            return item;
        }
    }

    // peek method
    public char peek() {
        if (isEmpty())
            throw new EmptyStackException();
        else {
            return stackArray[sizeCount - 1];
        }
    }

    // isEmpty method
    public boolean isEmpty() {
        return sizeCount == 0;
    }

    // expand method
    public void expand() {
        stackArray = Arrays.copyOf(stackArray, stackArray.length * 2);
    }

    // display
    public void display() {
        if (isEmpty())
            throw new EmptyStackException();
        else {
            System.out.println("Stack contents:");
            for (int i = 0; i < sizeCount; i++)
                System.out.print(stackArray[i] + " ");
            System.out.println();
        }
    }

    // main
    public static void main(String[] args) {
        CharStack stack = new CharStack(4);

        stack.push('A');
        stack.push('B');
        stack.push('C');
        stack.push('D');

        stack.display();

        System.out.println("Current top: " + stack.peek());
        System.out.println("Element popped: " + stack.pop());
        stack.display();
    }
}
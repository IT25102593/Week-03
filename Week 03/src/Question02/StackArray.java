package Question02;

public class StackArray
{
    private char[] stack;
    private int capacity;
    private int top;


    public StackArray(int size) {
        capacity = size;
        stack = new char[size];
        top = -1;
    }


    public void push(char item) {
        // check whether stack is full
        if (isFull()) {
            System.out.print("Stack Overflow: cannot add more elements");
            return;
        }
        stack[++top] = item;
    }


    public char pop() {
        if (isEmpty()) {
            System.out.print("Stack Underflow: cannot pop empty");
            return '0';
        }
        return stack[top--];
    }


    public char peek() {
        if (isEmpty()) {
            System.out.print("Stack is empty");
            return '0';
        }
        return stack[top];
    }


    public boolean isEmpty() {
        return top == -1;
    }


    public boolean isFull() {
        return top == capacity;
    }


    public void display() {
        if (isEmpty()) {
            System.out.print("Stack is empty");
            return;
        }
        System.out.print("Stack elements: ");

        for (int i = 0; i <= top; i++) {
            System.out.print(stack[i] + " ");
        }
        System.out.println();
    }

}






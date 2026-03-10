package Question01;

public class Main
{
    public static void main(String[] args)
    {
        StackArray stack = new StackArray(5);

        stack.push(10);
        stack.push(20);
        stack.push(30);

        stack.display();

        System.out.println("Peek: " + stack.peek());
        System.out.println("Pop: " + stack.pop());
        System.out.println("Is stack empty? " + stack.isEmpty());
        System.out.println("is stack full? " + stack.isFull());

        stack.display();
    }
}

package Quetion03;

import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter an expression with parantheses: ");
        String expression = input.next();

        StackArray stack = new StackArray(expression.length());

        if (stack.isBalanced(expression))
            {
            System.out.println("The expression is balanced");
            }
        else
            {
            System.out.println("The expression is not balanced");
            }


    }
}

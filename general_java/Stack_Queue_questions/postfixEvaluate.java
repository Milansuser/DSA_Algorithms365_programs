package general_java.Stack_Queue_questions;
// Evaluate a postfix expression and return the result.
// Hint: use a stack.
// Input to the function:  ['2','3','1','*','+','9','-']
// Return from the function:  -4

public class postfixEvaluate
{
    int size;
    int top;
    int[] stack;

    //constructor
    postfixEvaluate(int size)
    {
        this.size=size;
        top=-1;
        stack=new int[size];
    }

    boolean isEmpty()
    {
        return top==-1;
    }

    boolean isFull()
    {
        return top==size-1;
    }

    void push(int value)
    {
        if(isFull())
        {
            System.out.println("stack is full");
            return;
        }
        top++;
        stack[top]=value;
    }

    int pop()
    {
        if(isEmpty())
        {
            System.out.println("stack is empty");
            return -1;
        }
        int value=stack[top];
        top--;

        return value;
    }

    int stackTop()
    {
        if(isEmpty())
        {
            System.out.println("stack is empty");
            return -1;
        }

        return stack[top];
    }

    /*boolean isOperator(String t)
    {
        return t.equals("+") || t.equals("-") || t.equals("*") || t.equals("/");
    }*/

    int evaluate(String[] tokens)
    {
        for(String t : tokens)
        {
            //if(isOperator(t))
            if(t.equals("+") || t.equals("-") || t.equals("*") || t.equals("/"))
            {
                int b=pop();   // right operand first
                int a=pop();   // then left operand
                int result=0;

                switch(t)
                {
                    case "+": result=a+b; break;
                    case "-": result=a-b; break;
                    case "*": result=a*b; break;
                    case "/": result=a/b; break;
                }
                push(result);
            }
            else
            {
                push(Integer.parseInt(t));
            }
        }
        return pop();
    }

    public static void main(String[] args)
    {
        String[] input={"2","3","1","*","+","9","-"};

        postfixEvaluate p=new postfixEvaluate(input.length);
        System.out.println("Result: "+p.evaluate(input));   // Result: -4
    }
}
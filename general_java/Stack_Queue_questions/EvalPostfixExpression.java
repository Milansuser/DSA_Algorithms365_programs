package general_java.Stack_Queue_questions;
// Evaluate a postfix expression and return the result.
// Hint: use a stack.
// Input to the function:  ['2','3','1','*','+','9','-']
// Return from the function:  -4

class stackMethod
{
    int size;
    int top;
    int[] stack;

    //constructor
    stackMethod(int size)
    {
        this.size=size;   // fixed: was this.size=5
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

    //stackTop
    int stackTop()
    {
        if(isEmpty())
        {
            System.out.println("stack is empty");
            return -1;
        }

        return stack[top];
    }

    // peek
    int peek(int position)
    {
        int index=top-position+1;

        if(index<0 || index>top)
        {
            System.out.println("invalid index");
            return -1;
        }

        return stack[index];
    }

    void display()
    {
        if(isEmpty())
        {
            System.out.println("cant be displayed because no elements");
            return;
        }
        System.out.println("\nStack elements: ");

        for(int i=top;i>=0;i--)
        {
            System.out.println(stack[i]);
        }
    }
}

public class postfixEvaluate
{
    stackMethod s;

    //constructor
    postfixEvaluate(int size)
    {
        s=new stackMethod(size);   // stack created in constructor
    }

    boolean isOperator(String t)
    {
        return t.equals("+") || t.equals("-") || t.equals("*") || t.equals("/");
    }

    int evaluate(String[] tokens)
    {
        for(String t : tokens)
        {
            if(isOperator(t))
            {
                int b=s.pop();   // right operand first
                int a=s.pop();   // then left operand
                int result=0;

                switch(t)
                {
                    case "+": result=a+b; break;
                    case "-": result=a-b; break;
                    case "*": result=a*b; break;
                    case "/": result=a/b; break;
                }
                s.push(result);
            }
            else
            {
                s.push(Integer.parseInt(t));
            }
        }
        return s.pop();
    }

    public static void main(String[] args)
    {
        String[] input={"2","3","1","*","+","9","-"};

        postfixEvaluate p=new postfixEvaluate(input.length);
        System.out.println("Result: "+p.evaluate(input));   // Result: -4
    }
}
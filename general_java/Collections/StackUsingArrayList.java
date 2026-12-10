package general_java.Collections;

import general_java.LinkedListByStack.StackLL;

import java.util.ArrayList;

public class StackUsingArrayList
{
    int size=0;
    ArrayList<Integer> StackList;

    StackUsingArrayList(int size)
    {
        this.size=size;
        this.StackList=new ArrayList<Integer>();
    }

    int top=-1;
    public boolean inEmptyMethod()
    {
        return StackList.isEmpty();
    }

    public boolean isFull()
    {
        return top==StackList.size()-1;
    }

    public void push(int value)
    {
        if(this.StackList.size()==this.size)
        {
            System.out.println("stack is full");
            return;

        }
        /*if(isFull())
        {
            System.out.println("Stack if Full");
            return;
        }*/
        top++;
        StackList.add(value);
    }

    public int pop()
    {
        if(inEmptyMethod())
        {
            System.out.println("stack is empty so cant be popped");
            return -1;
        }
        int popItem=StackList.get(top);
        top--;
        return popItem;

    }

    public int peek()
    {
        if(inEmptyMethod())
        {
            System.out.println("stack is empty cant be get the peek element");
            return -1;
        }
        return StackList.get(top);

    }


}

package general_java.LinkedListByStack;

public class StackLL
{
    Node top;
    StackLL()
    {
        top=null;
    }

    //push
    public void push(int data)
    {
        Node newNode=new Node(data);
        newNode.next=top; // head --> top
        top=newNode;
        System.out.println("Value pushed: "+data);

    }

    // pop
    public int pop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is empty ");
            return -1;
        }
        int value=top.data;
        top=top.next;
        return value;

    }

    //peek top element is returned
    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("stack is empty");
            return -1;
        }
        return top.data; // -->  30
    }

    // top = position (1)
    public int peek(int position)
    {
        if(position<=0)
        {
            System.out.println("position is invalid");
            return -1;
        }

        Node temp=top; // --> top address to temp
        int count=1;

        while(temp!=null && count<position)
        {
            temp=temp.next;
            count++;
        }
        if(temp==null)
        {
            System.out.println("position doesnt exist");
            return -1;
        }
        return temp.data;

    }
    public boolean isEmpty()
    {
        return top==null;
    }

    // Display
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("stack is empty");
            return;
        }
        System.out.println("top");
        Node temp=top;
        while(temp!=null)
        {
            System.out.println("| "+temp.data+" |");
            temp=temp.next;
        }

    }

}

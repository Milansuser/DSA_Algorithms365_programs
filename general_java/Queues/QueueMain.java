package general_java.Queues;

public class QueueMain
{
    int size;
    int front;
    int rear;
    int[] queue;

    QueueMain(int size)
    {
        this.size=size;
        front=-1;
        rear=-1;

    }

    public void enQueue(int value)
    {
        if(isFull())
        {
            System.out.println("queue is full");
            return;
        }
        rear++;
        queue[rear]=value;

        System.out.println(value+" Inserted");
    }

    public int dequeue()
    {
        if(isEmpty()){
            System.out.println("queue is empty");
            return -1;
        }
        front++;
        return queue[front];

    }

    // isEmpty
    public boolean isEmpty()
    {
        return front==rear;
    }

    public boolean isFull()
    {
        return rear==size-1;
    }

    // first Element --> peek
    public int first()
    {
        if(isEmpty()){
            System.out.println("queue is empty");
            return -1;
        }
        return queue[front+1];
    }

    //last Element
    public int lastElement()
    {
        if(isEmpty())
        {
            System.out.println("queue is empty");
            return -1;
        }
        return queue[rear];
    }

    public void display()
    {
        if(isEmpty())
        {
            System.out.println("queue is empty");
            return;
        }
        System.out.println("front");
        for(int i=front+1;i<=rear;i++)
        {
            System.out.println(queue[i]);
            System.out.println("-------------------");
        }
        System.out.println("Rear");
    }

}

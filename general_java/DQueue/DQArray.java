package general_java.DQueue;

public class DQArray
{
    // Step - 1: create dequeue set variables
    int front;
    int rear;
    int size;
    int [] dequeue; // Many this --> [ ]

    // constructor
    public DQArray(int size)
    {
        this.size=size;
        dequeue=new int[size];

        // Initially
        front=-1;
        rear=-1;
    }
    // Insert from front
    public void InsertFront(int value)
    {
        // step - 1 : Overflow
        if(front==0 && rear==size-1 || front==rear+1)
        {
            System.out.println("Dequeue Overflow");
            return;
        }

        //Step - 2 : if empty insert an element move rear and front
        if(front==-1)
        {
            front=rear=0;
        }

        // Step - 3 : circular movement check
        else if (front==0)
        {
            front=size-1;
        }

        //Step - 4 : Move front Insert form front
        else
        {
            front--;
        }

        //Step - 5 : Insert
        dequeue[front]=value;

    }

    // Insert from Rear
    public void insertRear(int value)
    {
        // step - 1 Check Overflow
        if(front==0 && rear==size-1 || front==rear+1)
        {
            System.out.println("overflow");
            return;
        }

        //Step - 2 : if empty insert an element move rear and front
        if(front==-1)
        {
            front=rear=0;
        }

        // Step - 3 : circular movement
        else if (rear==size-1) {
            rear=0;
        }

        // Step - 4 : Move rear
        else
        {
            rear++;
        }

        // Step - 5 : insert element
        dequeue[rear]=value;

    }

    // Delete from rear
    public int deleteFromRear()
    {
        // Step - 1 : check Underflow
        if(rear==-1)
        {
            System.out.println("underflow");
            return -1;
        }

        // Step - 2 : store value before deleting
        int value=dequeue[rear];

        // Step - 3 : single element to delete
        if(front==rear)
        {
            front=rear = -1;
        }

        // Step - 4 : circular movement
        else if(rear==0)
        {
            rear=size-1;
        }

        // Step - 5 : move rear
        else{
            rear--;
        }
        return value;
    }

    // delete from front
    public int deleteFromFront()
    {
        // Step - 1 : underflow
        if(front==-1)
        {
            System.out.println("underflow");
            return -1;
        }
        int value=dequeue[front];
        // Step - 2 : single element
        if(front==rear)
        {
            front=rear=-1;
        }

        // Step - 3 : circular movement
        else if (front==size-1) {
            front=0;
        }
        // Step - 4 : move front
        else{
            front++;
        }
        return value;
    }

    // Display
    public void display()
    {
        if(front==-1)
        {
            System.out.println("DQueue is empty");
            return;
        }
        System.out.println("DQueue");

        int i=front;
        while(true)
        {
            System.out.println(dequeue[i]+" ");
            if(i==rear)
            {
                break;
            }
            i=(i+1) % size;
            System.out.println();
        }
    }


}

package general_java.CorcularQueues;

// Circular Using Array
// Approach :
// 1. One Array location is left empty
// bcoz: to handle empty and full case
// 2. front points to the empty location before the first element
// 3. Rear points to last inserted element
// Empty condition: front == rear
// Full condition: (rear+1) % size
// Because one location is always empty, an array of size N can store only N-1 elements

// Enqueue - O(1);
// Dequeue - O(1);
// Space : O(n);

public class CircularQueue
{
    int size;
    int rear;
    int front;
    int[] queue;

    // constructor - creates a circ queue
    // initially front and rear = 0;
    // Queue is empty now

    CircularQueue(int size)
    {
        this.size=size;
        front =0;
        rear=0;
        queue=new int[size];

    }

    // check for is Queue is full
    // Queue becomes full when the next position to rear becomes equal to front

    public boolean  isFull()
    {
        return (rear + 1) % size == front;
    }

    //check empty
    // queue becomes empty when front points to posn of rear
    public boolean isEmpty()
    {
        return front == rear;
    }

    //enque - inserts an element
    // steps :
    // 1. Check if the quque is full
    // 2. Move rear one step ahead
    // 3. queue[rear] = value
    public void enqueue(int value)
    {
        if(isFull())
        {
            System.out.println("Queue is full");
            return;
        }

        rear = (rear + 1) % size;

        queue[rear] = value;
    }

    //dequeue -- deletes element
    // steps :
    // 1. check for empty
    // 2. Move front
    // 3. return deleted element
    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        front = (front + 1) % size;

        return queue[front];
    }

    //see whats at front -- front() / peek()
    // return the front element without removing it.
    public int front()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        return queue[(front + 1) % size];
    }

    //display
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Quque is empty");
            return;
        }

        int i = (front + 1) % size;

        do{
            System.out.println(queue[i] + " ");

            i = (i + 1) % size;
        }while(i != (rear + 1) % size);

        System.out.println();
    }
}

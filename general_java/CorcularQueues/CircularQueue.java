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


}

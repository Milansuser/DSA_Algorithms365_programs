package general_java.QueueUsingLL;

// Queue implementation using LinkedList
// Insertion will be done from Rear
// Deletion will be made from Front
// TC: Enqueue --> O(1) , Dequeue --> O(1) , ifEmpty --> O(1) , display --> O(n)
// SC: one Node uses O(1) therefore total space used is O(n)


public class QueueLL
{
    Node front; // sets to null by jvm
    Node rear; // sets to null by jvm

    QueueLL()
    {
        front=null;
        rear=null;
        // null is added for here only for safety --> better to do
    }

    //IsEmpty
    public boolean isEmpty()
    {
        return front==null;
    }

    // Enqueue
    public void enqueue(int value)
    {
        // Step - 1 : Create a Node
        Node newNode=new Node(value); // 10

        // Step - 2 : Check if isEmpty
        if(isEmpty())
        {
            front=newNode;
            rear=newNode;
            return;
        }

        // Step - 3 Queue already has many nodes
        else
        {
            // connect last node to new node
            rear.next=newNode;

            // Move Rear
            rear=newNode;
        }

        System.out.println("Inserted value "+ value);

    }

    // Delete from front
    public int dequeue()
    {
        // Step - 1 : check isEmpty
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        // Step - 2: Store deleted vale
        int value=front.data;

        // Step - 3 : move front
        front=front.next;

        //Step - 4 : if queue became empty rear also should point to null
        if(front==null) // Queue is empty
        {
            rear=null; // to establish Garbage collection
        }

        return value;
    }

    // Peek
    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("queue is empty");
            return -1;
        }
        return front.data; // first valid element
    }

    // Display
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("queue is empty");
            return;
        }

        Node temp=front;
        System.out.print("front --> ");

        while(temp!=null)
        {
            System.out.print(temp.data);
            if(temp.next!=null)
            {
                System.out.print(" --> ");
            }
            temp=temp.next;
        }
        System.out.print(" <- Rear ");
    }



}

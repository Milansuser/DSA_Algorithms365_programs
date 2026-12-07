package general_java.QueueUsingLL;

//Represents one node of Queue
public class Node
{
    int data; // Stored data
    Node next; // Stores address of next node

    Node(int data)
    {
        this.data=data;
        this.next=null;
    }
}

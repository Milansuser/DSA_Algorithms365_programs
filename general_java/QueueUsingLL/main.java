package general_java.QueueUsingLL;

public class main
{
    public static void main(String[] args) {
        // object
        QueueLL queue=new QueueLL();

        System.out.println("-------------------------");
        System.out.println("Initially");
        System.out.println("-------------------------");

        queue.display();

        System.out.println();

        queue.isEmpty(); // --> True

        System.out.println("-------------------------");
        System.out.println("Enqueue");
        System.out.println("-------------------------");
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);

        System.out.println();
        queue.display();

        System.out.println();

        System.out.println("front element: "+ queue.peek()); // 10 --> front

        System.out.println();

        System.out.println("-------------------------");
        System.out.println("Dequeue");
        System.out.println("-------------------------");

        System.out.println(queue.dequeue());
        System.out.println();
        queue.display();

        System.out.println();

        System.out.println("-------------------------------");

        System.out.println("Dequeue");
        System.out.println("-------------------------------");
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());

        System.out.println();
        queue.display();

        System.out.println("is Empty: "+queue.isEmpty());

        System.out.println();

        System.out.println(queue.dequeue()); // -1
        System.out.println();
        System.out.println("try peek: "+queue.peek());


    }
}

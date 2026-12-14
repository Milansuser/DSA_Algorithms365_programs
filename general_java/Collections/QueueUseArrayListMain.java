package general_java.Collections;

public class QueueUseArrayListMain {

    public static void main(String[] args)
    {
        QueueUseArrayList q=new QueueUseArrayList(4);
        q.push(10);
        q.push(20);
        q.push(30);
        q.push(40);

        System.out.println("POP: "+q.pop());
        q.push(40);
        System.out.println(q.peek());
        System.out.println(q.pop());
        System.out.println(q.pop());

        System.out.println(q.peek());




    }
}

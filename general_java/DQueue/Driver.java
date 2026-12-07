package general_java.DQueue;

public class Driver
{
    static void main(String[] args) {
        DQArray dq=new DQArray(5);
        System.out.println("Insert Rear");
        dq.insertRear(10);
        dq.insertRear(20);
        dq.insertRear(30);

        dq.display();
        System.out.println();

        System.out.println("Insert from front");
        dq.InsertFront(5);
        dq.InsertFront(2);

        dq.display();
        System.out.println();

        System.out.println("Delete from front"+dq.deleteFromFront());
        dq.display();

        System.out.println();

        System.out.println("delete from Rear: "+dq.deleteFromRear());
        dq.display();

        System.out.println();

        System.out.println("insert Rear");
        dq.insertRear(40);
        dq.display();

        System.out.println("insert front");
        dq.InsertFront(1);
        dq.display();


    }
}

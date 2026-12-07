package DoubleEndedQueue;

public class DequeueMainDriver {

    public static void main(String[] args) {

        Dequeue dq = new Dequeue(5);

        System.out.println("Insert at Rear");

        dq.InsertRear(10);
        dq.InsertRear(20);
        dq.InsertRear(30);
        dq.InsertRear(40);
        dq.InsertRear(50);

        System.out.println();

        dq.InsertFront(5);
        dq.InsertFront(2);

        dq.display();

        System.out.println();

        System.out.println("Delete Front : " + dq.deleteFront());
        dq.display();

        System.out.println();

        System.out.println("Delete Rear : " + dq.deleteRear());
        dq.display();

        System.out.println();

        System.out.println("Insert Rear");
        dq.InsertRear(40);
        dq.display();

        System.out.println();

        System.out.println("Insert Front");
        dq.InsertFront(1);
        dq.display();

    }
}
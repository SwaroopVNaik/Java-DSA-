package Queue;

public class CircularQueueDriver 
{
    public static void main(String[] args) 
    {
        CircularQueue CQueue = new CircularQueue(7);

        CQueue.enqueue(10);
        CQueue.enqueue(20);
        CQueue.enqueue(30);
        CQueue.enqueue(40);
        CQueue.enqueue(50);
        CQueue.enqueue(60);

        System.out.println();

        CQueue.display();

        System.out.println();

        // System.out.println("Deleted : ");

        System.out.println("Deleted : " + CQueue.dequeue());
        System.out.println("Deleted : " + CQueue.dequeue());

        System.out.println();

        CQueue.display();

        System.out.println();

        CQueue.enqueue(70);
        CQueue.enqueue(80);

        CQueue.display();
    }
}

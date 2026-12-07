package Queue;

// Driver Program

public class MainQueueLL {

    public static void main(String[] args) 
    {
        QueueLL queue = new QueueLL();

        System.out.println("----------");
        System.out.println("Initially");
        System.out.println("------------");

        queue.display();

        System.out.println();

        System.out.println("Is Empty : " + queue.isEmpty());

        System.out.println("\n----------");
        System.out.println("Enqueue");
        System.out.println("------------");

        queue.Enqueue(10);
        queue.Enqueue(20);
        queue.Enqueue(30);
        queue.Enqueue(40);
        queue.Enqueue(50);

        System.out.println();

        queue.display();

        System.out.println();

        System.out.println("\n----------");
        System.out.println("dequeue");
        System.out.println("------------");

        System.out.println("Remove One element : " + queue.Dequeue());

        System.out.println();

        queue.display();

        System.out.println();

        System.out.println("--------------------------------");

        System.out.println(queue.Dequeue());
        System.out.println(queue.Dequeue());
        System.out.println(queue.Dequeue());
        System.out.println(queue.Dequeue());

        queue.display();

        System.out.println();

        System.out.println("Is Empty : " + queue.isEmpty());

        System.out.println();

        System.out.println("Try One More Dequeue : " + queue.Dequeue());

        System.out.println();

        System.out.println("Try peek : " + queue.peek());


    }

}

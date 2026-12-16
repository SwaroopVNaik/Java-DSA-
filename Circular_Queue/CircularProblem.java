package Circular_Queue;

import java.util.Queue;

public class CircularProblem {

    public static int getCountOfElements(CircularQueue Cqueue)
    {
        int count = 0;

        int index = Cqueue.front + 1 % Cqueue.size;

        while(index <= Cqueue.rear)
        {
            count = count + 1;

            index = index + 1;
        }

        return count;
    }
    
    public static void main(String[] args) 
    {
        CircularQueue Cqueue = new CircularQueue(5);

        Cqueue.enqueue(1);
        Cqueue.enqueue(2);
        Cqueue.enqueue(3);
        Cqueue.enqueue(4);

        System.out.println("The Total Count Of Elements : " + getCountOfElements(Cqueue));

    }

}

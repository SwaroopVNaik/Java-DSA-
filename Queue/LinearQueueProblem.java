package Queue;

import java.util.Queue;

public class LinearQueueProblem {

    // Problem 1
    public static void revDisplay(QueueArray Queue)
    {

        System.out.println("Reverse Diplay : ");
        Queue.reverseDisplay();

        
    }

    // Probem 2
    public static int countElements(QueueArray Queue)
    {
        int count = 0;

        System.out.println("Total Number of Elements in the Queue : ");
        for(int i = Queue.front + 1; i <= Queue.rear; i ++)
        {
            count = count + 1;
        }

        return count;
    }

    // Problem 3
    public static boolean searchKey(int key, QueueArray Queue)
    {
        boolean result = false;

        for(int i = Queue.front + 1; i <= Queue.rear; i ++)
        {
            if(Queue.queue[i] == key)
            {
                result = true;
                break;
            }
        }

        return result;

    }
    
    // Problem 4
    public static int getPosition(int pos, QueueArray Queue)
    {
        int value = 0;

        for(int i = Queue.front + 1; i <= Queue.rear; i = i + 1)
        {
            if(i == 3)
            {
                value = Queue.queue[i];
                break;
            }
        }

        return value;
    }

    // problem 5
    public static int countOfEvenNumbers(QueueArray Queue)
    {
        int count = 0;

        for(int i = Queue.front + 1; i <= Queue.rear; i ++ )
        {
            if(Queue.queue[i] % 2 == 0)
            {
                count = count + 1;
            }
        }

        return count;
    }

    // problem 6
    public static int getMaxElementFromTheQueue(QueueArray Queue)
    {
        int max = 0;     
        for(int i = Queue.front + 1; i <= Queue.rear; i ++ )
        {
            if(max < Queue.queue[i])
            {
                max = Queue.queue[i];
            }
        }

        return max;
    }

    // problem 7
    public static void deleteFrontElements(QueueArray Queue, int posV1)
    {
        for(int index = Queue.front + 1; index <= posV1; index = index + 1)
        {
            Queue.dequeue();
        }

        Queue.display();
    }

    // problem 8
    public static void deleteEvens(QueueArray Queue)
    {
        int count = 0;
        for(int i = Queue.front + 1; i <= Queue.rear; i++)
        {
            if(Queue.queue[i] % 2 != 0)
            {
                count = count + 1;
            }
        }

        int [] temp = new int[count];
        int index = 0;

         for(int i = Queue.front + 1; i <= Queue.rear; i++)
        {
            if(Queue.queue[i] % 2 != 0)
            {
                temp[index++] = Queue.queue[i];
            }
        }

        for(int x : temp)
        {
            System.out.println(x);
        }
    }

    public static void main(String[] args) 
    {
        // Adding Values in Queue
        QueueArray Queue = new QueueArray(5);

        Queue.enqueue(1);
        Queue.enqueue(2);
        Queue.enqueue(3);
        Queue.enqueue(4);
        Queue.enqueue(5);

        // Reverse display
        revDisplay(Queue);

        // count elements
        int totalElements = countElements(Queue);

        System.out.println("The Total ELements are : " + totalElements);

        // Search key
        int key = 5;
        boolean result = searchKey(key, Queue);

        System.out.println("The Key is Found : " + result);

        // Get Position
        int pos = 3;
        int value = getPosition(pos, Queue);

        System.out.println("The Value found " + value + " at position " + pos);

        // even Count
        int evenCount = countOfEvenNumbers(Queue);

        System.out.println("Count Of Even Numbers : " + evenCount);

        // Get max
        int max = getMaxElementFromTheQueue(Queue);

        System.out.println("The max Element in the Queue : " + max);

        // delete front elements n times
        int posV1 = 2;
        // deleteFrontElements(Queue, posV1);

        // Remove all Evens

        deleteEvens(Queue);
    }

}

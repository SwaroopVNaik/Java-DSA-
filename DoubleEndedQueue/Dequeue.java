package DoubleEndedQueue;

public class Dequeue 
{
    // Step 1 : Declare Varibales -- blueprint
    int size;
    int front;
    int rear;
    int [] dequeue; // many things []

    public Dequeue(int size)
    {
        this.size = size;
        dequeue = new int[size];

        // initially Queue is Empty
        front = -1;
        rear = -1;
    }

    // Insert from front : 
    public void InsertFront(int value)
    {
        // Step 1 : check overFlow
        if((front == 0 && rear == size - 1) || (front == rear + 1))
        {
            System.out.println("Dequeue overFlow");
            return;
        }

        // step 2 : Empty Dequeue
        if(front == -1)
        {
            front = rear = 0;
        }
        // step 3 : circular moment
        else if(front == 0)
        {
            front = size - 1;
        }

        // step 4 : Move Front backWard (F--)
        else
        {
            front = front - 1;
        }
        // step 5 : insert Elements

        dequeue[front] = value;
    }

    public void InsertRear(int value)
    {
        // Step 1 : OverFlow Check
        if ((front == 0 && rear == size - 1) || (front == rear + 1))
        {
            System.out.println("Dequeue Over flow");
            return;
        }

        // Step 2 : Empty Dequeue
        if(front == -1)
        {
            front = rear = 0;
        }

        // Step 3 : Cicuclar Movement
        else if(rear == size - 1)
        {
            rear = 0;
        }
        // step 4 : Move Rear Forward 
        else
        {
            rear = rear + 1;
        }
        // step 5 : Insert ELement
        dequeue[rear] = value;
    }

    // delete from front
    public int deleteFront()
    {
        // Step 1 : Underflow
        if(front == -1)
        {
            System.out.println("Deqeueu Underflow");
            return -1;
        }
        
        int value = dequeue[front];

        // Step 2 : Single element
        
        if(front == rear)
        {
            front = rear - 1;
        }
        // Step 3 : Circular Movement
        else if(front == size - 1)
        {
            front = 0;
        }
        // step 4 : Move Front forward
        else
        {
            front = front + 1;
        }

        return value;
    }

    // Delete from rear
    public int deleteRear()
    {
        // Step 1 : underflow
        if(rear == -1)
        {
            System.out.println("Underflow");
            return -1;
        }

        int value = dequeue[rear];

        // step 2 : Single element
        if(front == rear)
        {
            front = rear = -1;
        }

        // step 3 : circular movement
        else if(rear == 0)
        {
            rear = size - 1;
        }
        // step 4 : Move Rear backward
        else
        {
            rear = rear - 1;
        }

        return value;
    }

    // Display()
    public void display()
    {
        if(front == -1) 
        {
            System.out.println("The Dequeue Empty");
            return;
        }

        System.out.println("Dequeue");

        int i = front;

        while(true)
        {
            System.out.println(dequeue[i] + " ");

            if(i == rear)
            {
                break;
            }

            i = (i + 1) % size;

        }

        System.out.println();
    }

}

package Circular_Queue;

public class CircularQueue 
{
    int front;
    int rear;
    int size;
    int [] Cqueue;

    public CircularQueue(int size)
    {
        this.size = size;
        front = 0;
        rear = 0;
        Cqueue = new int[size];
    }

    public boolean isFull()
    {
        return (rear + 1) % size == front;
    }

    public boolean isEmpty()
    {
        return front == rear;
    }

    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("The Queue is Empty : ");
            return -1;
        }

        return Cqueue[front + 1];
    }

    public void enqueue(int value)
    {
        
        if(isFull())
        {
            System.out.println("The Queue is Full");
            return;
        }

        rear++;
        Cqueue[rear] = value;
    }

    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("The Queue is Empty");
            return -1;
        }

        front++;
        return Cqueue[front];
    }

    public void display()
    {
        if(isEmpty())
        {
            System.out.println("The Queue is EMpty : ");
            return;
        }

        int index = (front + 1) % size;
        do
        {
            System.out.println(Cqueue[index] + " ");
            index = (index + 1) % size;

        }while(index != (rear + 1) % size);

    }

}
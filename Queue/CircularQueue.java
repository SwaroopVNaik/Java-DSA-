package Queue;

// circular queue using array
// Approach :
// 1. One array location is always left empty -> scarifice 1
// because to avoid the ambiguity of empty or full.
// 3. front points to the empty location before the first element (front = 0)

// 4. last points to last inserted element
// Empty Condition : front == rear
// Full condition : rear + 1 % size == front;
// because one location is always empty, an array of size n can store n - 1 elements
// Time Complexity : Enqueue O(1), Dequeue O(1);
// Space Complexoty : O(n)

public class CircularQueue 
{
    int size;
    int front;
    int rear;
    int [] Cqueue;

    // constructor - creats a circular queue
    // initially : front = 0, rear = 0;
    // CQueue is empty coz front == rear;

    public CircularQueue(int size)
    {
        this.size = size;
        Cqueue = new int[size];
        front = 0;
        rear = 0;
    }

    // check is the queue is full 
    // Queue becomes full when next position of rear becomes front

    public boolean isFull()
    {
        return (rear + 1) % size == front;
    }

    // check is the queue is empty
    // queue is empty when front == rear
    public boolean isEmpty()
    {
        return front == rear;
    }

    // insert element : Enqueue
    // steps : 
    // 1. check queue is full
    // 2. move rear one step
    // 3. Insert element
    public void enqueue(int value)
    {
        if(isFull())
        {
            System.out.println("The Queue is Full");
            return;
        }

        rear = (rear + 1) % size;
        Cqueue[rear] = value;
    }

    // remove element : Dequeue
    // steps :
    // 1. check queue is empty.
    // 2. move front one step.
    // 3. return element

    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("The Queue is Empty ");
            return -1;
        }

        front = (front + 1) % size;
        int value = Cqueue[front];
        return value;
    }

    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("The Queue is Empty");
            return -1;
        }

        return Cqueue[front + 1 % size];
    }

    // display
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("The Queue is Empty");
            return;
        }

        int index = (front + 1) % size;
        do
        {
            
            System.out.println(Cqueue[index] + " ");
            index = (index + 1) % size;

        }while(index != (rear + 1) % size);

        System.out.println();
    }


}

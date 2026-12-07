package Queue;

// Queue using Linked List 
// Insertion :  Rear will take care.
// Deletion  :  front will take care 
// FIFO :(First In First Out)
// Time Complexity : 
// Enqueue : O(1)
// Dequeue : O(1)

// Peek : O(1)
// Display : O(n)
// IsEmpty : O(1)

// Space Complexity : One node use O(1) Space.therefor total space used is O(n)

public class QueueLL
{
    // Initialy Queue Has Node, hence front = null, rear = null
    // front points to firstNode , front Points to lastNode when there is one node

    Node front; // null -- java 
    Node rear;  // null -- java

    public QueueLL()
    {
        // For safety you do this even though java has already set we are doing it.
        front = null;
        rear = null;
    }

    // IsEmpty()

    public boolean isEmpty()
    {
        return front == null;
    }

    // Enqueue()

    public void Enqueue(int value)
    {
        // Step 1 : create a new node

        Node newNode = new Node(value);

        // Step 2 : check if the queue isEmpty 

        if(isEmpty())
        {
            front = newNode;
            rear = newNode;
        }
        // Step 3 : If queue already has Nodes
        else
        {
            rear.next = newNode; // connect last Node to new Node
            rear = newNode; // move rear
        }

        System.out.println(value + " Inserted ");
    }

    public int Dequeue()
    {
        // step 1 : check isEmpty()

        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return - 1;
        }
        // step 2 : store deleted value
        else
        {
            int value = front.data;

            // step 3 : move front
            front = front.next;

            // Step 4 : if Queue become Empty, rear also should become null
            if(front == null)
            {
                rear = null;
            }

            // return deleted value 
            return value;
        }
    }

    // peek() -> peek is itself called as front
    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty : ");
            return -1;
        }

        return front.data;
    }

    // display()
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty : ");
            return;
        }

        Node temp = front;

        while(temp.next != null)
        {
            System.out.println(temp.data);

            if(temp.next != null)
            {
                System.out.println("-->");
            }

            temp = temp.next;
        }

        System.out.println("<--Rear");
    }
}


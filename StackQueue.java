public class StackQueue 
{
    int size;
    int front;
    int rear;
    int [] addstack;
    int [] removestack;

    public StackQueue(int size)
    {
        front = 0;
        rear = 0;
        this.size = size;
        addstack = new int[size];
        removestack = new int[size];
    }

    public boolean isEmpty()
    {
        return front == rear;
    }

    public boolean isFull()
    {
        return rear == addstack.length - 1;
    }

    public void push(int value)
    {
        if(isFull())
        {
            System.out.println("Overflow");
            return;
        }

        rear = rear + 1;
        addstack[rear] = value;
    }

    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return  -1;
        }

        return addstack[front + 1];
    }

    public int pop()
    {
        if(isEmpty())
        {
            System.out.println("Underflow");
            return -1;
        
        }

        int index = 0;
        while (index < addstack.length) 
        {
            removestack[index] = addstack[front + 1];

            index = index + 1;
        }

        return removestack[rear];
    }


}

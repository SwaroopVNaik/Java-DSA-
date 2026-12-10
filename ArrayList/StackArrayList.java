package ArrayList;
import java.util.*;

public class StackArrayList 
{
    int size;
    ArrayList <Integer> stack;

    public StackArrayList(int size)
    {
        this.size = size;
        stack = new ArrayList<>(size);
    }

    // push
    public void push(int data)
    {
        if(stack.size() == this.size)
        {
            System.out.println("Stack is Full");
            return;
        }

        stack.addLast(data);
    }

    // pop
    public int pop()
    {
        if(stack.isEmpty())
        {
            System.out.println("The stack is underflow");
            return -1;
        }
        int value = stack.removeLast();
        return value;
    }

    // peek
    public int peek()
    {
        if(stack.isEmpty())
        {
            System.out.println("Stack is Empty");
            return -1;
        }

        int value = stack.getLast();
        return value;
    }

    // diplay
    public void display()
    {
        if(stack.isEmpty())
        {
            System.out.println("The Stack is Empty : ");
            return;
        }

        for(int index = stack.size()- 1; index >= 0; index = index - 1)
        {
            System.out.println(stack.get(index));
        }
    }
    

}


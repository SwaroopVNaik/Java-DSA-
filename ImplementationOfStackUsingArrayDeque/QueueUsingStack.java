package ImplementationOfStackUsingArrayDeque;
import java.util.ArrayDeque;

public class QueueUsingStack {

    int size;
    
    ArrayDeque <Integer> addStack = new ArrayDeque<>();
    ArrayDeque <Integer> removeStack = new ArrayDeque<>();

    public void enqueue(Integer Data)
    {
        // simply add
        addStack.add(Data);
    }

    public Integer dequeue()
    {
        // 1. if you have elements in remove stack, remove and sent it back;
        // 2. if remove stack is empty and add stack is not  empty
        // 2.1 pop one by one all elements from addstack and push them to remove stack
        // 3. add stack is also empty - return negative case

        if(addStack.isEmpty() && removeStack.isEmpty())
        {
            return -1;
        }

        if(!removeStack.isEmpty())
        {
            return removeStack.remove();
        }

        if(!addStack.isEmpty())
        {
            while(!addStack.isEmpty())
            {
                removeStack.push(addStack.pop());
                break;
            }
        }
        
        return removeStack.pop();
    }

    public Integer peek()
    {
        if(removeStack.isEmpty() && addStack.isEmpty())
        {
            return -1;
        }

        return addStack.peek();
    }

    public void display()
    {
        if(addStack.isEmpty())
        {
            System.out.println("The Stack is Empty");
            return;
        }

        for(int values : addStack)
        {
            System.out.println(values);
        }
    }

}

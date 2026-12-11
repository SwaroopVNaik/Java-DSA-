package ImplementationOfStackUsingArrayDeque;
public class QueueUsingStackMain {
    
    public static void main(String[] args) 
    {
        QueueUsingStack myStack = new QueueUsingStack();

        myStack.enqueue(10);
        myStack.enqueue(20);

        System.out.println("Deleted : " + myStack.dequeue());

        myStack.enqueue(30);
        myStack.enqueue(40);
        myStack.enqueue(50);

        System.out.println("Top element in the Stack");
        System.out.println(myStack.peek());

        System.out.println("Elements in the Stack : ");
        myStack.display();

        System.out.println("Deleting elements in the Stack : ");
        System.out.println(myStack.dequeue());
        System.out.println(myStack.dequeue());
        System.out.println(myStack.dequeue());
        System.out.println(myStack.dequeue());
        System.out.println(myStack.dequeue());

        System.out.println("After Deleting all Elements Deleting once gain");
        System.out.println(myStack.dequeue());

    }

}

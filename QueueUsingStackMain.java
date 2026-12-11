public class QueueUsingStackMain {
    
    public static void main(String[] args) 
    {
        QueueUsingStack myStack = new QueueUsingStack();

        myStack.enqueue(10);
        myStack.enqueue(20);
        myStack.enqueue(30);
        myStack.enqueue(40);
        myStack.enqueue(50);

        myStack.display();

        System.out.println(myStack.dequeue());
        myStack.dequeue();
    }

}

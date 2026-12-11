package Deque;
import java.util.*;
public class DeQueueDemo {
    
    public static void DeQueueDemo()
    {
        ArrayDeque <Integer> myqueue = new ArrayDeque<>();

        // Integer
        // Queue method returns true or false
        myqueue.push(1);
        System.out.println(myqueue);

        myqueue.offer(2);
        System.out.println(myqueue);
        myqueue.offerFirst(3);
        System.out.println(myqueue);
        myqueue.offerLast(4);
        System.out.println(myqueue);

        // poll method
        // if empty they return null
        System.out.println(myqueue.poll());
        System.out.println(myqueue.pollFirst());
        System.out.println(myqueue.pollLast());

        // Queue methods throw the exception
        myqueue.add(5);
        System.out.println(myqueue);
        myqueue.addFirst(6);
        System.out.println(myqueue);
        myqueue.addLast(7);
        System.out.println(myqueue);

        // remove
        System.out.println(myqueue.removeFirst());
        System.out.println(myqueue.removeLast());

        System.out.println(myqueue.pop());
        System.out.println(myqueue.peek());
    }

    public static void main(String[] args) {
        
        DeQueueDemo();
    }

}

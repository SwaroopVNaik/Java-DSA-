package ArrayList;

public class StackArrayMain {

    public static void main(String[] args) {
        
        StackArrayList mystack = new StackArrayList(5);

        mystack.push(10);
        mystack.push(20);
        mystack.push(30);
        mystack.push(40);
        mystack.push(50);

        mystack.display();

        System.out.println("The Deleted Element : " + mystack.pop());

        System.out.println("After Deleting Display : ");

        mystack.display();

        mystack.push(60);

        System.out.println("The top Element in the stack : " + mystack.peek());

        mystack.pop();
        mystack.pop();
        mystack.pop();
        mystack.pop();
        mystack.pop();
        mystack.pop();

        mystack.peek();
    }

}

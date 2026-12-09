
package GenericStack;

public class GenericStackMain {

    public static void main(String[] args) {

        // Integer Stack
        StackGenerics<Integer> mystack = new StackGenerics<>(10);

        mystack.push(5);
        mystack.push(6);

        System.out.println(mystack.peek());


        // String Stack
        StackGenerics<String> myStackStr = new StackGenerics<>(10);

        myStackStr.push("algo");

        System.out.println(myStackStr.peek());
    }
}

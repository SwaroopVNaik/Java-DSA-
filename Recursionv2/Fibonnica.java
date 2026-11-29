package Recursionv2;

public class Fibonnica {

    public static void main(String[] args) {

        int result = Fibo(5);

        System.out.println("The Fibo result : " + result);

        trail(5);

    }


    static void trail(int n)
    {
        if(n == 0)
        {
            System.out.println("we hit (base) stop condition");
            return;
        }

        System.out.println("Number Printed : :" + n);
        trail(n - 1);
    }

    static int Fibo(int n)
    {
        if(n < 2)
        {
            return n;
        }

        int firstNumber = Fibo(n - 2);
        int secondNumber = Fibo(n - 1);

        int result = firstNumber + secondNumber;

        return result;
    }
}



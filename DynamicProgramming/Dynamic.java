package DynamicProgramming;

import java.util.Arrays;

public class Dynamic {

    public static void main(String[] args) {

        // int result = Fibo(5);

        // System.out.println("The Fibo result : " + result);

        // trail(5);

        // System.out.println("Recursion Printing number 1 to n");
        // printNumbersInIncreasingOrder(5);

        // System.out.println("Recursion Printing number n to 1");
        // FunctiontoPrintBackward(10);

        int NV2 = 3;
        for(int index = 0; index <= NV2; index = index + 1)
        {
            System.out.println(fiboV1(index));
        }

        int [] memo = new int[NV2 + 1];
        Arrays.fill(memo, -1);
        System.out.println("result of fibonicca with memoization : " + fiboV2(NV2, memo));

        int stairs = 3;
        System.out.println("Possible ways to climb " + stairs + " : " + ClimbingStairV1(stairs));

        int [] memoStairs = new int[stairs + 1];
        Arrays.fill(memoStairs, -1);
        System.out.println("Possible ways to climb " + stairs + " : " + ClimbingStairV2(stairs, memoStairs));

        int [] coins = {1, 2, 3};
        int amount = 3;

        int result = coinRecursiveHelper(amount, coins);

        System.out.println("Maximum Coins Required : " + result);

        int fiboNumber = 6;
        long resultV2 = fiboniccaSeries(fiboNumber);

        System.out.println("Fibo Number : " + resultV2);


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

    static void printNumbersInIncreasingOrder(int max)
    {
        // Termination Condition : 
        if(max == -1)
        {
            return;
        }

        // Logic to handle the current Data
        System.out.println("Number : " + max);

        // Recursive Call
        printNumbersInIncreasingOrder(max - 1);

    }
 
    static void FunctiontoPrintBackward(int n)
    {
        if(n == 0)
        {
            return;
        }

        System.out.println("Number : " + n);
        FunctiontoPrintBackward(n - 1);
    }

    // Top Down Approach (algorithms)
    static int fiboV1(int n)
    {
        if(n < 2)
        {
            return n;
        }

        int firstNumber = fiboV1(n - 2);
        int secondNumber = fiboV1(n - 1);

        int result = firstNumber + secondNumber;

        return result;
    }

    // with Memoization
    static int fiboV2(int n, int [] memo)
    {
        if(n < 2)
        {
            return n;
        }

        if(memo[n] != -1)
        {
            return memo[n];
        }

        int firstNumber = fiboV2(n - 2, memo);
        int secondNumber = fiboV2(n - 1, memo);
        int result = firstNumber + secondNumber;
        memo[n] = result; // Save the result to memory for re - use

        return result;

    }

    // Climbing stars without memoization
    static int ClimbingStairV1(int stairs)
    {
        if(stairs <= 1)
        {
            return stairs;
        }

        int climbOneStair = ClimbingStairV1(stairs - 1);
        int climbTwoStair = ClimbingStairV1(stairs - 2);
        int possibleWay = climbOneStair + climbTwoStair;

        return possibleWay;
    }

    static int ClimbingStairV2(int stairs, int [] memo)
    {
        if(stairs <= 1)
        {
            return stairs;
        }

        if(memo[stairs] != -1)
        {
            return memo[stairs];
        }

        int climbOneStair = ClimbingStairV2(stairs - 1, memo);
        int climbTwoStair = ClimbingStairV2(stairs - 2, memo);
        int result = climbOneStair + climbTwoStair;
        memo[stairs] = result;

        return result;

    }

    static int coinRecursiveHelper(int amount, int [] coins)
    {
        if(amount == 0)
        {
            return 0;
        }

        if(amount < 0)
        {
            return 500;
        }

        int fewestCoins = 500;

        for(int coin : coins)
        {
            int remainingAmount = coinRecursiveHelper(amount - coin, coins);

            if(remainingAmount != fewestCoins)
            {
                int totalCoinsRequired = remainingAmount + 1;

                fewestCoins = Math.min(fewestCoins, totalCoinsRequired);
            }
        }

        return fewestCoins;

    }

    // Bottom - Up Approach
    static long fiboniccaSeries(int fiboNumber)
    {
        long [] fibo = new long[fiboNumber + 1];
        int fiboIndex = 2;

        //initial Seeding
        fibo[0] = 0; 
        fibo[1] = 1;

        for(int index = 2; index <= fiboNumber; index = index + 1)
        {
            long number =  fibo[index - 1] + fibo[index - 2];

            fibo[fiboIndex++] = number;
        }

        long number = fibo[fibo.length - 1];

        return number;
    }
}

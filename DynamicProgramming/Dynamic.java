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


        // -------------- Bottom Up Approach -----------------------------------

        int fiboNumber = 6;
        long resultV2 = fiboniccaSeries(fiboNumber);

        System.out.println("Fibo Number : " + resultV2);

        int NumberOfStairs = 3000;
        long resultV3 = totalNumberOfWaysToClimbStairs(NumberOfStairs);

        System.out.println("The Total Number Of Ways To Climb The Stairs : " + resultV3);

        int [] values = {5, 2, 8, 3, 5, 9, 2, 7, 3, 8, 1, 5, 4, 2, 9};

        int [] resultV4 = getDuplicateValues(values);
        for(int x : resultV4)
        {
            System.out.print(x + " ");
        }

        getDuplicateValuesV2(values);

        getDuplicateValuesWithHelpOfBoolean(values);

        getDuplicateValueSingle(values);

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

    static long totalNumberOfWaysToClimbStairs(int NumberOfStairs)
    {
        long [] stairs = new long[NumberOfStairs + 1];
        int stairsIndex = 2;

        stairs[0] = 1;
        stairs[1] = 1;

        for(int index = 2; index <= NumberOfStairs; index = index + 1)
        {
            long number = stairs[index - 1] + stairs[index - 2];

            stairs[stairsIndex++] = number;
        }

        long waysToClimbTheStairs = stairs[stairs.length - 1];

        return waysToClimbTheStairs;
    }

    static int [] getDuplicateValues(int [] values)
    {

        int [] newArray = new int[values.length];
        int newIndex = 0;

        int index = 0;
        int lastIndex = values.length - 1;

        while(index < lastIndex)
        {
            if(values[index] == values[lastIndex])
            {
                newArray[newIndex++] = values[index];
                lastIndex = values.length - 1;
                index = index + 1;
            }
            else
            {
                lastIndex = lastIndex - 1;
            }
        }

        int countElements = 0;

        for(int x : newArray)
        {
            if(x != 0)
            {
                countElements = countElements + 1;
            }
        }

        int [] newArrayV2 = new int[countElements];
        int newIndexV2 = 0;

        for(int z : newArray)
        {
            if(z != 0)
            {
                newArrayV2[newIndexV2 ++ ] = z;
            }
        }

        return newArrayV2;

    }

    static void getDuplicateValuesV2(int [] values)
    {
        int [] newArray = new int[values.length + 1];

        for(int index = 0; index < values.length; index = index + 1)
        {
            newArray[values[index]]++;
        }

        for(int index = 0; index < newArray.length; index = index + 1)
        {
            if(newArray[index] > 1)
            {
                System.out.println(index);
            }
        }

        
    }

    static void getDuplicateValuesWithHelpOfBoolean(int [] values)
    {
        // boolean -> 1 byte
        boolean [] isDuplicate = new boolean[values.length];

        for(int index = 0; index < values.length; index = index + 1)
        {
            if(isDuplicate[values[index]] == true)
            {
                System.out.println(values[index]);
            }
            else
            {
                isDuplicate[index] = true;
            }
        }
    }

    static void getDuplicateValueSingle(int [] values)
    {
        for(int index = 0; index < values.length; index = index + 1)
        {
            int number = Math.abs(values[index]);

            if(values[number] > 0)
            {
                values[number] = values[number] * -1;
            }
            else
            {
                System.out.println("final : "  + number);
            }

        }
    }
}

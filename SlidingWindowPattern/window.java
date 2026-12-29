package SlidingWindowPattern;

public class window {
    
    public static void getSumOfEveryWindow(int [] array, int k)
    {
        int sum = 0;
        for(int index = 0; index < k; index = index + 1)
        {
            sum += array[index];
        }

        System.out.println(sum);

        for(int index = k; index < array.length; index = index + 1)
        {
            // Step 1 => 
            // (previous sum) - array[(last previous index) - (next coming index)]
            sum = sum - array[index - k];

            // Step 2 =>
            // (step 1 result) + (incoming element)
            sum = sum + array[index];

            System.out.println(sum);
        }

    }

    public static void getMinimumSumOfKConsecutiveElements(int [] array,int k)
    {
        int sum = 0;

        for(int index = 0; index < k; index = index + 1)
        {
            sum += array[index];
        }

        int minimumSum = sum;

        for(int index = k; index < array.length; index = index + 1)
        {
            sum = sum - array[index - k];

            sum = sum + array[index];

            if(sum < minimumSum)
            {
                minimumSum = sum;
            }
        }

        System.out.println("The Minimum sum of consecutive elements is : " + minimumSum);
    }

    public static void getMaximumSumOfKConsecutiveElements(int [] array,int k)
    {
        int sum = 0;

        for(int index = 0; index < k; index = index + 1)
        {
            sum += array[index];
        }

        int maximumSum = sum;

        for(int index = k; index < array.length; index = index + 1)
        {
            sum = sum - array[index - k];

            sum = sum + array[index];

            if(sum > maximumSum)
            {
                maximumSum = sum;
            }
        }

        System.out.println("The Maximum sum of consecutive elements is : " + maximumSum);
    }

    public static void main(String[] args) 
    {

        int [] array = {2, 4, 6, 8, 10};
        int k = 3;

        getSumOfEveryWindow(array, k);

        int [] arrayV1 = {4, 2, 7, 1, 8, 3};
        getMinimumSumOfKConsecutiveElements(arrayV1, k);

        int [] arrayV3 = {2, 1, 5, 1, 3, 2};
        getMaximumSumOfKConsecutiveElements(arrayV3, k);

    }

}

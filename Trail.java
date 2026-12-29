import java.util.*;

public class Trail 
{
    static boolean validpalindrome(String s)
    {
        boolean isPalindrome = true;

        int left = 0;
        int right = s.length() - 1;

        while(left < right)
        {
            if(s.charAt(left) == s.charAt(right))
            {
                left++;
                right--; 
            }

            if(s.charAt(left) != s.charAt(right))
            {
                left++;

                if(s.charAt(left) != s.charAt(right))
                {
                    right--;
                }

                if(s.charAt(left) != s.charAt(right))
                {
                    isPalindrome = false;
                    break;
                }
            }

        }

        return isPalindrome;
    }

    public static int getNumber(int [] array)
    {
        HashMap <Integer, Integer> map = new HashMap<>();
        for(int num : array)
        {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        return 0;
    }

    public static void merge(int[] nums1, int m, int[] nums2, int n) 
    {
        if(nums1 == null || nums1.length == 0)
        {
            return;
        }

        if(nums2 == null || nums2.length == 0)
        {
            return;
        }

        int secondIndex = 0;
        int index = 0;
        while(index < nums1.length && secondIndex < nums2.length)
        {
            if(nums1[index] == 0)
            {
                nums1[index] = nums2[secondIndex ++];
                index = index + 1;
            }
            else
            {
                index = index + 1;
            }
        }
        
        for(int i = 0; i < nums1.length; i++)
        {
            for(int j = i + 1; j < nums1.length; j++)
            {
                // Swapping
                if(nums1[i] > nums1[j])
                {
                    int temp = nums1[i];
                    nums1[i] = nums1[j];
                    nums1[j] = temp;
                }
            }
        }
    }

    public static void slidingWindow() 
    {

        int[] arr = {2, 4, 6, 8, 10};

        int k = 3;

        int sum = 0;

        int maximumSum = 0;


        // STEP 1: Calculate the first window

        for (int i = 0; i < k; i++) {

            sum = sum + arr[i];

        }

        maximumSum = sum;


        // STEP 2: Start sliding the window

        for (int i = k; i < arr.length; i++) {

            // Remove the element leaving the window

            sum = sum - arr[i - k];

            // Add the new element entering the window

            sum = sum + arr[i];

            // Check whether the current sum is maximum

            if (sum > maximumSum) {

                maximumSum = sum;

            }

        }


        // STEP 3: Print the answer

        System.out.println("Maximum Sum: " + maximumSum);

    }

    public static void main(String[] args) {
        
        // String s = "abc";
        // System.out.println(validpalindrome(s));

        // int [] array = {3, 2, 3};
        // System.out.println(getNumber(array));

        int [] arrayV1 = {1, 2, 3, 0, 0, 0};
        int [] arrayV2 = {2, 5, 6};

        merge(arrayV1, 3,  arrayV2, 3);

        slidingWindow();
    }
}

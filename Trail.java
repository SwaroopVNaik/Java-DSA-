import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Trail {

    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) 
    {

        HashSet <Integer> setOne = new HashSet<>();

        for(int index = 0; index < nums1.length; index = index + 1)
        {
            setOne.add(nums1[index]);
        }

        HashSet <Integer> setTwo = new HashSet<>();

        for(int index = 0; index < nums2.length; index = index + 1)
        {
            setTwo.add(nums2[index]);
        }

        ArrayList <Integer> array1 = new ArrayList<>();

        for(int index = 0; index < nums1.length; index = index + 1)
        {
            if(!setTwo.contains(nums1[index]))
            {
                if(!array1.contains(nums1[index]))
                {
                    array1.add(nums1[index]);
                }
            }
        }

        ArrayList <Integer> array2 = new ArrayList<>();

        for(int index = 0; index < nums2.length; index = index + 1)
        {
            if(!setOne.contains(nums2[index]))
            {
                if(!array2.contains(nums1[index]) && index < nums1.length)
                {
                    array2.add(nums2[index]);
                }
            }
        }

        List<List<Integer>> uniqueElements = new ArrayList<>();

        uniqueElements.add(array1);
        uniqueElements.add(array2);

        return uniqueElements;
    }


    public static void main(String[] args) {

        int [] nums1 = {-73};

        int [] nums2 = {-66, 9, -54, -32, 94, 11};

        Trail obj = new Trail();

        obj.findDifference(nums1, nums2); 

    }
}


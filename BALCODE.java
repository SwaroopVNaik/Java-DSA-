import java.util.Arrays;

public class BALCODE 
{
    public static void balCode(int [] array)
    {
        int i = 0;
        int j = 0;

        while(i < array.length && j < array.length)
        {
            if(i == array.length - 1 && j == array.length - 1 && i == j)
            {
                if(array[i] == array[j])
                {
                    array[j] = -1;
                    break;
                }
            }

            if(i < array.length && j < array.length)
            {
                if(array[i] == array[j])
                {
                    j++;
                }
            }

            if(i < array.length && j < array.length)
            {
                if(array[i] > array[j])
                {
                    array[j] = -1;
                    j++;
                }
            }

            if(i < array.length && j < array.length)
            {
                if(array[j] > array[i])
                {
                    array[i] = array[j];
                    i++;
                }
            }

        }

        System.out.println(Arrays.toString(array));
    }
    public static void main(String[] args) 
    {
        int [] array = {13, 14, 15, 13, 14, 13, 0, 5};
        balCode(array);
    }
}

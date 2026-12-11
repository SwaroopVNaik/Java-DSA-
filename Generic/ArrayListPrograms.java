// Why Generics ? 

// To build all such software in which we want to avoid duplicates,
// provide type safety when working with objects of different data types.
// They eliminate the need for explicit typecasting and allow us
// to write reusable code that works with different data types.

// why compiler feature ?
// why Runtime feature ? 

// why collections ?

/*
why ArrayList ?

Generally array has fixed size, it can't grow dynammically,
In Array Insertion -> best case - O(1) , worst Case -> O(n)

In linked list Searching / finding requires traversing so eventually the time complexity Increases

So to avoid this increase in time Complexity and disadavantages of the Array List was introduced

 -> Few important methods of Array List are : 

 add()
 remove()
 contains()
 get()
 getfirst()
 getlast()
 contains()

 what is hashsets and why hashsets ? 



*/

package Generic;
import java.util.*;
public class ArrayListPrograms {
    public static void main(String[] args) 
    {
        // it maintains the order 
        // It accepts duplicate names
        ArrayList <String> List1 = new ArrayList<>();
        List1.add("BalKrishana");
        List1.add("BalKrishana");
        List1.add("Praveen");
        List1.add("Suraj");
        List1.add("Rohanth");
        List1.add("Rohanth");
        List1.add("Roshan");
        List1.add("Roshan");

        // System.out.println(List1);

        ArrayList <String> List2 = new ArrayList<>();
        List2.add("Shashanak");
        List2.add("Siddarth");
        List2.add("shobrag");
        List2.add("Praveen");
        List2.add("Rohanth");

        // System.out.println(List2);

        // ArrayList<String> commonStudent = getCommonStudents(List1, List2);

        // System.out.println("The Common Students are : ");
        // System.out.println(commonStudent);

        // System.out.println("The Common Students Using HashSet : ");
        // ArrayList<String> commonStudentFast = getCommonStudentsFast(List1, List2);
        // System.out.println(commonStudentFast);

        // System.out.println("The Common Students using HashMap : ");
        // ArrayList <String> commonStudentHashMap = getCommonStudentsFastV2(List1, List2);
        // System.out.println(commonStudentHashMap);

        // int [] duplicateValues = {10, 20, 20, 30, 40, 50, 50};

        // printDuplicateValues(duplicateValues);

        // Anagram Using Hashmap
        String str1 = "sdfhjiuytrewsvbn";
        String str2 = "sdfhjiuytrewsvbnni";

        System.out.println("Anagram : ");
        System.out.println();

        boolean result = isAnagram(str1, str2);

        System.out.println("Is Anagram : " + result);

    }

    public static ArrayList<String> getCommonStudents(ArrayList <String> List1, 
                                                      ArrayList <String> List2
                                                     )
    {
        ArrayList <String> commonStudents = new ArrayList<>();

        // Big - O (n^2)
        for(String nameList1 : List1)
        {
            if(List2.contains(nameList1))
            {
                commonStudents.add(nameList1);
            }
        }

        return commonStudents;
    }

    public static ArrayList<String> getCommonStudentsFast(ArrayList <String> List1, 
                                                          ArrayList <String> List2
                                                          )
    {
        ArrayList <String> commonStudents = new ArrayList<>();

        HashSet <String> list1NameSet = new HashSet<>();
        for(String nameList1 : List1)
        {
            list1NameSet.add(nameList1.toLowerCase());
        }

        for(String nameList2 : List2)
        {
            if(list1NameSet.contains(nameList2.toLowerCase()))
            {
                commonStudents.add(nameList2);
            }
        }

        return commonStudents;
    }

    // Using HashMap
    public static ArrayList<String> getCommonStudentsFastV2(ArrayList <String> List1, 
                                                           ArrayList <String> List2
                                                           )
    {
        ArrayList <String> commonStudents = new ArrayList<>();

        HashMap <String, Integer> list1NameHashMap = new HashMap<>();
        for(String name1List : List1)
        {
            list1NameHashMap.put(name1List.toLowerCase(), 1);
        }

        for(String name2List : List2)
        {
            if(list1NameHashMap.containsKey(name2List.toLowerCase()))
            {
                commonStudents.add(name2List);
            }
        }

        return commonStudents;
    }

    public static void printDuplicateValues(int [] duplicateValues)
    {
        HashSet<Integer> map = new HashSet<>();

        for(int Values : duplicateValues)
        {
            if(!map.add(Values))
            {
                System.out.println("Duplicate : " + Values);
            }

        }

        // System.out.println(map);
    }

    public static boolean isAnagram(String str1, String str2)
    {
        if(str1.length() != str2.length())
        {
            return false;
        }

        // assume postive case find the evidence for negative scenario
        boolean result = true; 
        HashMap <Character, Integer>  str1map = new HashMap<>(); 
        HashMap <Character, Integer>  str2map = new HashMap<>(); 

        // adding the charcters in hashmap 1
        for(int index = 0; index < str1.length(); index = index + 1)
        {
            char ch = str1.charAt(index);

            if(str1map.containsKey(ch))
            {
                Integer count = str1map.get(ch);
                count++;
                str1map.put(ch, count);
            }
            else
            {
                str1map.put(ch, 1);
            }
        }

        // printing the values of hashmap1
        for(Character ch : str1map.keySet())
        {
            System.out.println(ch + " " + str1map.get(ch));
        }

        // scan Str2 and decrement the values in hash map 1
        for(int index = 0; index < str2.length(); index = index + 1)
        {
            char ch = str2.charAt(index);

            if(str1map.containsKey(ch))
            {
                result = false;
                break;
            }
            else
            {
                Integer count = str1map.get(ch);
                count--;
                str1map.put(ch, count);
            }
        }

        // check if all the key have zero
        for(Character ch : str1map.keySet())
        {
            Integer count = str1map.get(ch);
            if(count != 0)
            {
                result = false;
                break;
            }
        }

        return result;
    }
}
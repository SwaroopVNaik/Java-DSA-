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

        System.out.println(List1);

        ArrayList <String> List2 = new ArrayList<>();
        List2.add("Shashanak");
        List2.add("Siddarth");
        List2.add("shobrag");
        List2.add("Praveen");
        List2.add("Rohanth");

        System.out.println(List2);

        ArrayList<String> commonStudent = getCommonStudents(List1, List2);

        System.out.println("The Common Students are : ");
        System.out.println(commonStudent);

        System.out.println("The Common Students Fast : ");
        ArrayList<String> commonStudentFast = getCommonStudentsFast(List1, List2);
        System.out.println(commonStudentFast);

        System.out.println("The Common Students using HashMap : ");
        ArrayList <String> commonStudentHashMap = getCommonStudentsFastV2(List1, List2);
        System.out.println(commonStudentHashMap);
        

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

    

}

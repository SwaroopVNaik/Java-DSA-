package Anagram;

public class Gram {

    public static boolean checkIfAnagramUsingCharcaterArray(char [] letters, char [] lettersV2 )
    {
        boolean result = true;

        // Anagram -> Both the char Array length must be same 
        if(letters.length != lettersV2.length)
        {
            return false;
        }

        // the frequencyCounter array length is 26 cause we hv 26 english alphabates

        // if the input contains only lowercase in english alpha we can use 26
        // if the input contains digits, uppercase letters and other chars we use 65536
        int [] frequencyCounter = new int[65];

        // if the length is same we are comparing each letter in the array !
        for(int index = 0; index < letters.length; index = index + 1)
        {
            frequencyCounter[letters[index] - 'a']++;
            frequencyCounter[lettersV2[index] - 'a']--;
        }

        for(int checker : frequencyCounter)
        {
            if(checker != 0)
            {
                result = false;
                break;
            }
        }

        return result;
    }

    public boolean checkIfAnagramUsingCharcaterArrayUnicode(char alpha[], char [] alphaV2)
    {
        if(alpha.length != alphaV2.length)
        {
            return false;
        }

        int [] frequencyCounter = new int[65536];

        for(int index = 0; index < alpha.length; index = index + 1)
        {
            frequencyCounter[alpha[index]]++;
            frequencyCounter[alphaV2[index]]--;
        }

        boolean result = true;

        for(int checker : frequencyCounter)
        {
            if(checker != 0)
            {
                result = false;
                break;
            }
        }

        return result;
    }

    public static boolean checkIfAnagramUsingString(String word, String wordV2)
    {
        if(word.length() != wordV2.length())
        {
            return false;
        }

        int [] frequencyCounter = new int[26];

        for(int index = 0; index < word.length(); index = index + 1)
        {
            frequencyCounter[word.charAt(index) - 'a']++;
            frequencyCounter[word.charAt(index) - 'a']--;
        }

        boolean result = true;

        for(int checker : frequencyCounter)
        {
            if(checker != 0)
            {
                result = false;
                break;
            }
        }

        return result;
    }

    public static boolean checkIfAnagramUsingStringUnicode(String word, String wordV2)
    {
        if(word.length() != wordV2.length())
        {
            return false;
        }

        int [] frequencyCounter = new int[65536];

        for(int index = 0; index < word.length(); index = index + 1)
        {
            frequencyCounter[word.charAt(index)]++;
            frequencyCounter[word.charAt(index)]--;
        }

        boolean result = true;

        for(int checker : frequencyCounter)
        {
            if(checker != 0)
            {
                result = false;
                break;
            }
        }

        return result;
    }


    public static void main(String[] args) {
        
        // Anagram using character array 

        char [] letters = {'a', 'n', 'a', 'g', 'r', 'a', 'm'};

        char [] lettersV2 = {'m', 'a', 'r', 'g', 'a', 'n', 'a'};

        // Only lowerCase Letters a - z
        boolean status = checkIfAnagramUsingCharcaterArray(letters, lettersV2);

        System.out.println("Valid Anagram Character V1  : " + status);

        char [] alpha = {'R', 'A', 'C', 'E', 'C', 'A', 'R'};
        char [] alphaV1 = {'E', 'C', 'A', 'R', 'R', 'A', 'R'};

        Gram obj = new Gram();

        // any charcacter , uppercase, lowercase, digits
        boolean statusV2 = obj.checkIfAnagramUsingCharcaterArrayUnicode(alpha, alphaV1);

        System.out.println("Valid Anagram Character V2 : " + statusV2);

        // Anagram using String array

        String word = "anagram";
        String wordV2 = "anagram";

        // Only lowerCase Letters a - z
        boolean result = checkIfAnagramUsingString(word, wordV2);

        System.out.println("Valid Anagram Strings V1 : " + result);

        // any charcacter , uppercase, lowercase, digits
        boolean resultV2 = checkIfAnagramUsingStringUnicode(word, wordV2);

        System.out.println("Valid Anagram Strings V2 : " + resultV2);




    }

}

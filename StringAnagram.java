package javapractiseprogram;

import java.util.*;

public class StringAnagram {

    public static void main(String[] args) {
        String str1="silent";
        String str2="listen";

        str1=str1.toLowerCase();
        str2=str2.toLowerCase();

        if(str1.length() != str2.length()){
            System.out.println("Strings are not anagram");
            
        }else{
            char[] array1=str1.toCharArray();
            char[] array2=str2.toCharArray();

            Arrays.sort(array1);
            Arrays.sort(array2);

            if(Arrays.equals(array1, array2)){
                System.out.println("Strings are anagram");
            }else{
                System.out.println("Strings are not anagram");
            }
        }
    }
}

package javapractiseprogram;


import java.util.*;

public class CountOccuranceOfCharacter {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        boolean visited[]=new boolean[str.length()];

        for(int i=0; i< str.length(); i++)
        {
            if(visited[i]){
                continue;
            }
            char ch=str.charAt(i);
            int count=0;

            for(int j=0; j< str.length(); j++)
            {
                if(ch== str.charAt(j))
                {
                    count++;
                    visited[j]=true;
                }
            }
          System.out.println(ch + "=" +count);

        }
    }
}

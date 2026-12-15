package javapractiseprogram;
import java.util.Scanner;
public class CountDigitsInNumber {
	
	
	
	
	    public static void main(String[] args)
	    {
	        Scanner sc = new Scanner(System.in);
	        int number = sc.nextInt();
	        int originalNumber = number;

	        int digitCount = countNoOfDidits(number);
	        System.out.println("number of digit=" + digitCount);
	    }

	    private static int countNoOfDidits(int number)
	    {
	        int count = 0;
	        while (number != 0)
	        {
	            number = number / 10;   // FIXED
	            count++;
	        }
	        return count;
	    }
	

}

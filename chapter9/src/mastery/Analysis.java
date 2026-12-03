/*

Program: Analysis.java         Last Date of this Revision: (date)

Purpose: Create an Analysis application that prompts the user for numbers in the range 1 through 50, terminated by a sentinel, then performs the following analysis on the numbers:
		 - Determine the average number
		 
		 - Determine the maximum number
		 
		 - Determine the range (maximum - minimum)
		 
		 - Determine the median (the number that occurs the most often)
		 
		 - Displays a bar graph called a histogram that shows the numbers in each five-unit range (1-5, 6-10, 11-15, etc.).
		 

*/
package mastery;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Scanner;

public class Analysis 
{

	public static void main(String[] args) 
	{
		//Declare variables and create a new DecimalFormat
		final int FLAG = 99;
		double numRange;
		int maxNum, minNum, numMedian, userNum = 0, totalEntered = 0, totalValue = 0;
		DecimalFormat df = new DecimalFormat("0.00");
		
		//Create the ArrayList that will hold all the numbers the user enters
		ArrayList<Integer> userNums = new ArrayList<Integer>();
		
		//Create the numCount array that will be used to count how often a number appears in each five-unit range (index 0 is 1-5 range, index 1 is 6-10 range, etc)
		int[] numCount = new int[10];
		
		//Introduce the Scanner Class.
		Scanner input = new Scanner(System.in);
		
		//Create a while loop that will repeatedly prompt the user for a number between 1 to 50 until the user decides to quit
		while(FLAG != userNum)
		{
			//prompt the user for a number between 1 to 50 and record the answer
			System.out.print("Enter a number from 1 to 50 (99 to end): ");
			userNum = input.nextInt();
			
			//Use an if statement to check if the user entered a number outside of the 1 to 50 range
			if((userNum > 50 || userNum < 1) && FLAG != userNum)
			{
				//Display to the user that they must enter an integer between 1 and 50, or 99 if they want to quit the program
				System.out.println("You must enter an integer between 1 and 50, or enter 99 if you wish to quit.");
			}
			
			//Use an else if statement to check if the user entered a valid integer between 1 and 50
			else if((userNum >= 1 || userNum <= 50) && FLAG != userNum)
			{
				//Add the number the user entered to the userNums ArrayList
				userNums.add(userNum);
				
				//Add to the total value of all the numbers the user entered for average calculation
				totalValue += userNum;
				
				//Increase the total amount of numbers entered by 1
				totalEntered++;
			}
		}
		
		//After the user decides to quit calculate the average of all the numbers
		numRange = totalValue / 5;
		System.out.println("total value of nums entered: " + totalValue);
		System.out.println("Entered " + totalEntered + " total numbers");
		System.out.println(userNums);
		System.out.println("Range of all numbers: " + numRange);
		System.out.println("1-5:" + numCount[0]);
		System.out.println("6-10:" + numCount[1]);
		System.out.println("11-15:" + numCount[2]);
		System.out.println("16-20:" + numCount[3]);
		System.out.println("21-25:" + numCount[4]);
		System.out.println("26-30:" + numCount[5]);
		System.out.println("31-35:" + numCount[6]);
		System.out.println("36-40:" + numCount[7]);
		System.out.println("41-45:" + numCount[8]);
		System.out.println("46-50:" + numCount[9]);
		

	}

}
/*Screen dump



*/
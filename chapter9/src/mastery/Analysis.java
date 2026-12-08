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
	
	public static String rangeCheck(int num)
	{
		if(num >= 1 && num <= 5)
		{
			return("1-5");
		}
		
		else if(num >= 6 && num <= 10)
		{
			return("6-10");
		}
		
		else if(num >= 11 && num <= 15)
		{
			return("11-15");
		}
		
		else if(num >= 16 && num <= 20)
		{
			return("16-20");
		}
		
		else if(num >= 21 && num <= 25)
		{
			return("21-25");
		}
		
		else if(num >= 26 && num <= 30)
		{
			return("26-30");
		}
		
		else if(num >= 31 && num <= 35)
		{
			return("31-35");
		}
		
		else if(num >= 36 && num <= 40)
		{
			return("36-40");
		}
		
		else if(num >= 41 && num <= 45)
		{
			return("41-45");
		}
		
		else
		{
			return("46-50");
		}
	}

	public static void main(String[] args) 
	{
		//Declare variables and create a new DecimalFormat
		final int FLAG = 99;
		double allNumsAverage;
		int offset, numRange, medianOffset, numMedian = 0, userNum = 0, totalEntered = 0, totalValue = 0, maxNum = 0, minNum = 51;
		String rangeReturn;
		DecimalFormat df = new DecimalFormat("0.0");
		
		//Create the ArrayList that will hold all the numbers the user enters
		ArrayList<Integer> userNums = new ArrayList<Integer>();
		
		//Create the numCount array that will be used to count how often a number appears in each five-unit range (index 0 is 1-5 range, index 1 is 6-10 range, etc)
		int[] numCount = new int[10];
		
		//Create the countAllNums array that will count how often each individual number appears
		int[] countAllNums = new int[50];
		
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
		
		//Find the biggest number
		for(int num : userNums)
		{
			if(num > maxNum)
			{
				maxNum = num;
			}
		}
		
		//Find the smallest number
		for(int num : userNums)
		{
			if(num < minNum)
			{
				minNum = num;
			}
		}
		
		//Calculate the range of all the numbers the user entered
		numRange = maxNum - minNum;
		
		//After the user decides to quit calculate the average of all the numbers
		allNumsAverage = (double) totalValue / totalEntered;
		
		//Count how many times the numbers in each five-unit range appeared
		for(int num = 0; num < userNums.size(); num++)
		{
			offset = userNums.get(num);
			
			rangeReturn = rangeCheck(offset);
			
			if(rangeReturn.equals("1-5"))
			{
				numCount[0] += 1;
			}
			
			else if(rangeReturn.equals("6-10"))
			{
				numCount[1] += 1;
			}
			
			else if(rangeReturn.equals("11-15"))
			{
				numCount[2] += 1;
			}
			
			else if(rangeReturn.equals("16-20"))
			{
				numCount[3] += 1;
			}
			
			else if(rangeReturn.equals("21-25"))
			{
				numCount[4] += 1;
			}
			
			else if(rangeReturn.equals("26-30"))
			{
				numCount[5] += 1;
			}
			
			else if(rangeReturn.equals("31-35"))
			{
				numCount[6] += 1;
			}
			
			else if(rangeReturn.equals("36-40"))
			{
				numCount[7] += 1;
			}
			
			else if(rangeReturn.equals("41-45"))
			{
				numCount[8] += 1;
			}
			
			else
			{
				numCount[9] += 1;
			}
		}
		
		//Count how often each number appeared
		for(int num = 0; num < userNums.size(); num++)
		{
			medianOffset = userNums.get(num);
			
			countAllNums[medianOffset - 1] += 1;
		}
		
		//Find the biggest number in the countAllNums array to determine which number appeared the most
		for(int num : countAllNums)
		{
			if(num >= numMedian)
			{
				numMedian = num;
			}
		}
		
		//Find and record the value of the median
		for(int i = 0; i < countAllNums.length; i++)
		{
			if(countAllNums[i] == numMedian)
			{
				numMedian = i + 1;
			}
		}
		
		//Display the average of all the numbers to the user, the highest value the user entered, the range of all the numbers the user entered, and the median of all the numbers the user entered
		System.out.println("The average of the numbers entered are: " + df.format(allNumsAverage));
		System.out.println("The maximum number entered is: " + maxNum);
		System.out.println("The values have a range: " + numRange);
		System.out.println("The median value is: " + numMedian);
		
		//Display to the user that the next lines are what a histogram of all the numbers the user entered would look like
		System.out.println("A histogram of the data appears like:");
		
		//Display how often the numbers 1-5 appeared using one asterisk for each time a number 1-5 was entered
		System.out.print(" 1  -   5 : ");
		for(int i = 0; i < numCount[0]; i++)
		{
			if(i == (numCount[0] - 1))
			{
				System.out.println("*");
			}
			
			else
			{
				System.out.print("*");
			}
		}
		
		//Move to the next line if there was no numbers in the 1-5 range
		if(numCount[0] == 0)
		{
			System.out.println();
		}
		
		//Display how often the numbers 6-10 appeared using one asterisk for each time a number 6-10 was entered
		System.out.print(" 6  -  10 : ");
		for(int i = 0; i < numCount[1]; i++)
		{
			if(i == (numCount[1] - 1))
			{
				System.out.println("*");
			}
			
			else
			{
				System.out.print("*");
			}
		}
		
		//Move to the next line if there was no numbers in the 6-10 range
		if(numCount[1] == 0)
		{
			System.out.println();
		}
		
		//Display how often the numbers 11-15 appeared using one asterisk for each time a number 11-15 was entered
		System.out.print("11  -  15 : ");
		for(int i = 0; i < numCount[2]; i++)
		{
			if(i == (numCount[2] - 1))
			{
				System.out.println("*");
			}
			
			else
			{
				System.out.print("*");
			}
		}
		
		//Move to the next line if there was no numbers in the 11-15 range
		if(numCount[2] == 0)
		{
			System.out.println();
		}
		
		//Display how often the numbers 16-20 appeared using one asterisk for each time a number 16-20 was entered
		System.out.print("16  -  20 : ");
		for(int i = 0; i < numCount[3]; i++)
		{
			if(i == (numCount[3] - 1))
			{
				System.out.println("*");
			}
			
			else
			{
				System.out.print("*");
			}
		}
		
		//Move to the next line if there was no numbers in the 16-20 range
		if(numCount[3] == 0)
		{
			System.out.println();
		}
		
		//Display how often the numbers 21-25 appeared using one asterisk for each time a number 21-25 was entered
		System.out.print("21  -  25 : ");
		for(int i = 0; i < numCount[4]; i++)
		{
			if(i == (numCount[4] - 1))
			{
				System.out.println("*");
			}
			
			else
			{
				System.out.print("*");
			}
		}
		
		//Move to the next line if there was no numbers in the 21-25 range
		if(numCount[4] == 0)
		{
			System.out.println();
		}
		
		//Display how often the numbers 26-30 appeared using one asterisk for each time a number 26-30 was entered
		System.out.print("26  -  30 : ");
		for(int i = 0; i < numCount[5]; i++)
		{
			if(i == (numCount[5] - 1))
			{
				System.out.println("*");
			}
			
			else
			{
				System.out.print("*");
			}
		}
		
		//Move to the next line if there was no numbers in the 26-30 range
		if(numCount[5] == 0)
		{
			System.out.println();
		}
		
		//Display how often the numbers 31-35 appeared using one asterisk for each time a number 31-35 was entered
		System.out.print("31  -  35 : ");
		for(int i = 0; i < numCount[6]; i++)
		{
			if(i == (numCount[6] - 1))
			{
				System.out.println("*");
			}
			
			else
			{
				System.out.print("*");
			}
		}
		
		//Move to the next line if there was no numbers in the 31-35 range
		if(numCount[6] == 0)
		{
			System.out.println();
		}
		
		//Display how often the numbers 36-40 appeared using one asterisk for each time a number 36-40 was entered
		System.out.print("36  -  40 : ");
		for(int i = 0; i < numCount[7]; i++)
		{
			if(i == (numCount[7] - 1))
			{
				System.out.println("*");
			}
			
			else
			{
				System.out.print("*");
			}
		}
		
		//Move to the next line if there was no numbers in the 36-40 range
		if(numCount[7] == 0)
		{
			System.out.println();
		}
		
		//Display how often the numbers 41-45 appeared using one asterisk for each time a number 41-45 was entered
		System.out.print("41  -  45 : ");
		for(int i = 0; i < numCount[8]; i++)
		{
			if(i == (numCount[8] - 1))
			{
				System.out.println("*");
			}
			
			else
			{
				System.out.print("*");
			}
		}
		
		//Move to the next line if there was no numbers in the 41-45 range
		if(numCount[8] == 0)
		{
			System.out.println();
		}
		
		//Display how often the numbers 46-50 appeared using one asterisk for each time a number 46-50 was entered
		System.out.print("46  -  50 : ");
		for(int i = 0; i < numCount[9]; i++)
		{
			if(i == (numCount[9] - 1))
			{
				System.out.println("*");
			}
			
			else
			{
				System.out.print("*");
			}
		}
		

	}

}
/*Screen dump

#1:
Enter a number from 1 to 50 (99 to end): 46
Enter a number from 1 to 50 (99 to end): 48
Enter a number from 1 to 50 (99 to end): 8
Enter a number from 1 to 50 (99 to end): 7
Enter a number from 1 to 50 (99 to end): 28
Enter a number from 1 to 50 (99 to end): 28
Enter a number from 1 to 50 (99 to end): 99
The average of the numbers entered are: 27.5
The maximum number entered is: 48
The values have a range: 41
The median value is: 28
A histogram of the data appears like:
 1  -   5 : 
 6  -  10 : **
11  -  15 : 
16  -  20 : 
21  -  25 : 
26  -  30 : **
31  -  35 : 
36  -  40 : 
41  -  45 : 
46  -  50 : **


#2:
Enter a number from 1 to 50 (99 to end): 25
Enter a number from 1 to 50 (99 to end): 20
Enter a number from 1 to 50 (99 to end): 43
Enter a number from 1 to 50 (99 to end): 28
Enter a number from 1 to 50 (99 to end): 51
You must enter an integer between 1 and 50, or enter 99 if you wish to quit.
Enter a number from 1 to 50 (99 to end): 0
You must enter an integer between 1 and 50, or enter 99 if you wish to quit.
Enter a number from 1 to 50 (99 to end): 38
Enter a number from 1 to 50 (99 to end): 1
Enter a number from 1 to 50 (99 to end): 21
Enter a number from 1 to 50 (99 to end): 18
Enter a number from 1 to 50 (99 to end): 37
Enter a number from 1 to 50 (99 to end): 34
Enter a number from 1 to 50 (99 to end): 15
Enter a number from 1 to 50 (99 to end): 50
Enter a number from 1 to 50 (99 to end): 41
Enter a number from 1 to 50 (99 to end): 8
Enter a number from 1 to 50 (99 to end): 25
Enter a number from 1 to 50 (99 to end): 99
The average of the numbers entered are: 26.9
The maximum number entered is: 50
The values have a range: 49
The median value is: 25
A histogram of the data appears like:
 1  -   5 : *
 6  -  10 : *
11  -  15 : *
16  -  20 : **
21  -  25 : ***
26  -  30 : *
31  -  35 : *
36  -  40 : **
41  -  45 : **
46  -  50 : *


#3:
Enter a number from 1 to 50 (99 to end): 12
Enter a number from 1 to 50 (99 to end): 49
Enter a number from 1 to 50 (99 to end): 13
Enter a number from 1 to 50 (99 to end): 43
Enter a number from 1 to 50 (99 to end): 12
Enter a number from 1 to 50 (99 to end): 99
The average of the numbers entered are: 25.8
The maximum number entered is: 49
The values have a range: 37
The median value is: 12
A histogram of the data appears like:
 1  -   5 : 
 6  -  10 : 
11  -  15 : ***
16  -  20 : 
21  -  25 : 
26  -  30 : 
31  -  35 : 
36  -  40 : 
41  -  45 : *
46  -  50 : *


*/
/*

Program: RandomStats.java          Last Date of this Revision: (date)

Purpose: Create a RandomStats application that generates 500 random numbers between 0 and 9 and then displays the number of occurrences of each number.

*/
package mastery;

public class RandomStats 
{

	public static void main(String[] args) 
	{
		//Declare variables
		int offset, numGenerated;
		
		//Create numberCounts and storeNum arrays
		int[] numberCounts = new int[10];
		int[] storeNum = new int[500];
		
		//Create a for loop that will generate a random number and add that number to the storeNum array as a new element
		for(int addToList = 0; addToList < storeNum.length; addToList++)
		{
			numGenerated = (int) (Math.random() * 10);
			storeNum[addToList] = numGenerated;
		}
		
		//Create a for loop that will count how often each number appears
		for(int number = 0; number < storeNum.length; number++)
		{
			offset = storeNum[number];
			numberCounts[offset] += 1;
		}
		
		//Dsiplay the categories Number and Occurrences to the user
		System.out.printf("%-10s %-5s%n", "Number", "Occurrences");
		
		//Create a for loop that will display to the user how often each number appeared
		for(int i = 0; i < numberCounts.length; i++)
		{
			System.out.printf("%-10s %-5s%n", i, numberCounts[i]);
		}

	}

}
/*Screen dump



*/

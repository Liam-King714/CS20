/*

Program: RandomStats.java          Last Date of this Revision: 12/1/2026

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
		int[] storeNums = new int[500];
		
		//Create a for loop that will generate a random number and add that number to the storeNum array as a new element
		for(int addToList = 0; addToList < storeNums.length; addToList++)
		{
			numGenerated = (int) (Math.random() * 10);
			storeNums[addToList] = numGenerated;
		}
		
		//Create a for loop that will count how often each number appears
		for(int number = 0; number < storeNums.length; number++)
		{
			offset = storeNums[number];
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

Number     Occurrences
0          54   
1          47   
2          51   
3          44   
4          53   
5          59   
6          39   
7          40   
8          58   
9          55   


Number     Occurrences
0          53   
1          55   
2          49   
3          47   
4          46   
5          58   
6          49   
7          61   
8          48   
9          34   


Number     Occurrences
0          42   
1          38   
2          57   
3          53   
4          53   
5          38   
6          47   
7          58   
8          54   
9          60   


*/

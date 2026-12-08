package skillBuilders;

import java.util.ArrayList;

public class FindMedian 
{

	public static void main(String[] args) 
	{
		//Declare variables
		int offset, median = 0;
		int[] countNums = new int[50];
		ArrayList<Integer> nums = new ArrayList<Integer>();
		
		//add all the numbers to the array
		nums.add(46);
		nums.add(48);
		nums.add(8);
		nums.add(7);
		nums.add(28);
		nums.add(28);
		
		//find the median
		for(int num = 0; num < nums.size(); num++)
		{
			offset = nums.get(num);
			
			countNums[offset - 1] += 1;
		}
		
		//display how often each individual number appeared
		for(int num = 0; num < countNums.length; num++)
		{
			System.out.println((num + 1) + " appeared " + countNums[num] + " times.");
		}
		
		//Find the biggest number
		for(int num : countNums)
		{
			if(num >= median)
			{
				median = num;
			}
		}
		
		//Find and record the value of the median
		for(int i = 0; i < countNums.length; i++)
		{
			if(countNums[i] == median)
			{
				median = i + 1;
			}
		}
		System.out.println(median);

	}

}

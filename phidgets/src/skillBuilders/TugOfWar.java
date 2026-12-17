package skillBuilders;

import com.phidget22.*;

public class TugOfWar 
{

	public static void main(String[] args) throws Exception
	{
		//Declare variables flash speed 400 ms, final winner flash 300 on 500 off
		boolean redCheck = false, greenCheck = false;
		int redCount = 0, greenCount = 0;
		
		//Declare the win variable (true = red win, false = green win)
		boolean winCheck;
		
		//Create all inputs
		DigitalInput redButton = new DigitalInput();
		DigitalOutput redLED = new DigitalOutput();
		DigitalInput greenButton = new DigitalInput();
		DigitalOutput greenLED = new DigitalOutput();
		
		//Address all inputs
		redButton.setHubPort(0);
		redButton.setIsHubPortDevice(true);
		redLED.setHubPort(1);
		redLED.setIsHubPortDevice(true);
		greenButton.setHubPort(5);
		greenButton.setIsHubPortDevice(true);
		greenLED.setHubPort(4);
		greenLED.setIsHubPortDevice(true);
		
		//Open all inputs
		redButton.open(1000);
		redLED.open(1000);
		greenButton.open(1000);
		greenLED.open(1000);
		
		//Create tug of war loop
		while(redCount < 10 && greenCount < 10)
		{
			if(redCheck != redButton.getState())
			{
				if(redCheck == false)
				{
					redCount++;
				}
				
				redCheck = redButton.getState();
				
			}
			
			if(greenCheck != greenButton.getState())
			{
				if(greenCheck == false)
				{
					greenCount++;
				}
				
				greenCheck = greenButton.getState();
				
			}
			
		}
		
		//Flash both LEDs 3 times
		for(int i = 0; i < 3; i++)
		{
			redLED.setState(true);
			greenLED.setState(true);
			Thread.sleep(400);
			redLED.setState(false);
			greenLED.setState(false);
			Thread.sleep(500);
		}
		
		//Determine which person won the tug of war (red win = true, green win = false)
		if(redCount == 10)
		{
			winCheck = true;
		}
		else
		{
			winCheck = false;
		}
		
		//Make the program wait a second and a half to make sure both people are paying attention and to create suspense
		Thread.sleep(1500);
		
		if(winCheck == true)
		{
			for(int i = 0; i < 5; i++)
			{
				redLED.setState(true);
				Thread.sleep(250);
				redLED.setState(false);
				Thread.sleep(300);
			}
		}
		
		if(winCheck == false)
		{
			for(int i = 0; i < 5; i++)
			{
				greenLED.setState(true);
				Thread.sleep(250);
				greenLED.setState(false);
				Thread.sleep(300);
			}
		}
		

	}

}

package skillBuilders;

import com.phidget22.*;

public class UseButtonsAndLEDs 
{

	public static void main(String[] args) throws Exception
	{
		//Declare variables
		boolean redCheck = false, greenCheck = false;
		int redCount = 0, greenCount = 0;
		
		//Create all inputs and outputs
		DigitalInput redButton = new DigitalInput();
		DigitalOutput redLED = new DigitalOutput();
		DigitalInput greenButton = new DigitalInput();
		DigitalOutput greenLED = new DigitalOutput();
		
		//Address all inputs and outputs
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
		
		//Make red & green LED turn on when red & green (respectively) button is being pressed and off when they aren't active 
		while(true)
		{
			if(redButton.getState())
			{
				redLED.setState(true);
			}
			else
			{
				redLED.setState(false);
			}
			
			if(redCheck != redButton.getState())
			{
				if(redCheck == false)
				{
					redCount++;
					System.out.println("Red Button Pressed " + redCount + " times.");
				}
				
				redCheck = redButton.getState();
				
			}
			
			if(greenButton.getState())
			{
				greenLED.setState(true);
			}
			else
			{
				greenLED.setState(false);
			}
			
			if(greenCheck != greenButton.getState())
			{
				if(greenCheck == false)
				{
					greenCount++;
					System.out.println("Green Button Pressed " + greenCount + " times.");
				}
				
				greenCheck = greenButton.getState();
			}
		}

	}

}

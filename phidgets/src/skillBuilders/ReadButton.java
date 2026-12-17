package skillBuilders;

import com.phidget22.*;

public class ReadButton 
{
	public static void main(String[] args) throws Exception
	{
		//Declare variables
		boolean redCheck = false, greenCheck = false;
		
		//Create red and green button input
		DigitalInput redButton = new DigitalInput();
		DigitalInput greenButton = new DigitalInput();
		
		//Address the red button input
		redButton.setHubPort(0);
		redButton.setIsHubPortDevice(true);
		
		//Address the green button input
		greenButton.setHubPort(5);
		greenButton.setIsHubPortDevice(true);
		
		//Open
		redButton.open(1000);
		greenButton.open(1000);
		
		//Use phidget
		while(true)
		{
			if(redCheck != redButton.getState())
			{
				System.out.println("Red Button State: " + redButton.getState());
				redCheck = redButton.getState();
			}
			
			if(greenCheck != greenButton.getState())
			{
				System.out.println("Green Button State: " + greenButton.getState());
				greenCheck = greenButton.getState();
			}
		}
	}

}

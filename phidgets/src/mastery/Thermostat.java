package mastery;

import com.phidget22.*;

public class Thermostat 
{

	public static void main(String[] args) throws Exception
	{
		//Declare variable
		boolean rCheck = false, gCheck = false;
		float outputTimer = 0.00f;
		int setTemp = 21;
		
		//Create temperature sensor input, red button input & LED output, and green button input & LED output
		TemperatureSensor tempSensor = new TemperatureSensor();
		DigitalInput rButton = new DigitalInput();
		DigitalOutput rLED = new DigitalOutput();
		DigitalInput gButton = new DigitalInput();
		DigitalOutput gLED = new DigitalOutput();
		
		//Address red button input & LED output, and green button input & LED output
		rButton.setHubPort(0);
		rButton.setIsHubPortDevice(true);
		rLED.setHubPort(1);
		rLED.setIsHubPortDevice(true);
		gButton.setHubPort(5);
		gButton.setIsHubPortDevice(true);
		gLED.setHubPort(4);
		gLED.setIsHubPortDevice(true);
		
		//Open the connection between all inputs and outputs
		tempSensor.open(1000);
		rButton.open(1000);
		rLED.open(1000);
		gButton.open(1000);
		gLED.open(1000);
		
		//Create the Thermostat loop
		while(true)
		{
			//Check for input from the green button
			if(gCheck != gButton.getState())
			{
				if(gCheck == false)
				{
					//Increase set temp by 1 if the button was pressed
					setTemp++;
				}
				
				gCheck = gButton.getState();
				
			}
			
			//Check for input from the green button
			if(rCheck != rButton.getState())
			{
				if(rCheck == false)
				{
					//Decrease set temp by 1 if the button was pressed
					setTemp--;
				}
				
				rCheck = rButton.getState();
				
			}
			
			//Turn red or green LED on or off based off the temperature
			
			//Check if its been 10 seconds since the current and set temperatures were last outputted
			if(outputTimer == 0)
			{
				//Output current and set temperatures if the timer is at 0
				System.out.println("Set temperature: " + setTemp + "˚C");
				System.out.println("Current temperature: " + tempSensor.getTemperature() + "˚C");
				
				//Reset the timer to 10 more seconds
				outputTimer = 10.00f;
			}
			
			
			Thread.sleep(50);
			
			//Reduce timer count down by 0.1 seconds
			outputTimer = (float) (outputTimer - 0.05);
			
			//Round timer to 1 decimal due to minor math errors
			outputTimer = (float) (Math.round(outputTimer * 100.0) / 100.0);
		}

	}

}

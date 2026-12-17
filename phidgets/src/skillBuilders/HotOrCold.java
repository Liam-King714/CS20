package skillBuilders;

import com.phidget22.*;

public class HotOrCold 
{

	public static void main(String[] args) throws Exception
	{
		//Create temperature sensor input, and green LED, and red LED outputs
		TemperatureSensor tempSensor = new TemperatureSensor();
		DigitalOutput redLED = new DigitalOutput();
		DigitalOutput greenLED = new DigitalOutput();
		
		//Address the greenLED and redLED outputs
		redLED.setHubPort(1);
		redLED.setIsHubPortDevice(true);
		greenLED.setHubPort(4);
		greenLED.setIsHubPortDevice(true);
		
		//Open input and outputs
		tempSensor.open(1000);
		redLED.open(1000);
		greenLED.open(1000);
		
		//Create a loop that will turn the green LED on and red LED off when the temp is between 20°C and 24°C, and if it isn't in that range turn the red LED on and green off, and constantly display temperature to user
		while(true)
		{
			//if temp is between 20°C and 24°C turn green LED on and red LED off
			if(tempSensor.getTemperature() >= 20 && tempSensor.getTemperature() <= 24)
			{
				redLED.setState(false);
				greenLED.setState(true);
			}
			
			//If temp is below 20°C or above 24°C turn red LED on and green LED off
			else if(tempSensor.getTemperature() < 20 || tempSensor.getTemperature() > 24)
			{
				redLED.setState(true);
				greenLED.setState(false);
			}
			
			//Display current temperature to the user
			System.out.println("Temperature: " + tempSensor.getTemperature() + "°C");
			
			Thread.sleep(150);
			
		}

	}

}

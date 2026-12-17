package skillBuilders;

import com.phidget22.*;

public class TurnAllLEDOff 
{

	public static void main(String[] args) throws Exception
	{
		//create outputs
		DigitalOutput redLED = new DigitalOutput();
		DigitalOutput greenLED = new DigitalOutput();
		
		//address outputs
		redLED.setHubPort(1);
		redLED.setIsHubPortDevice(true);
		greenLED.setHubPort(4);
		greenLED.setIsHubPortDevice(true);
		
		//open outputs
		redLED.open(1000);
		greenLED.open(1000);
		
		//turn both LEDs off
		redLED.setState(false);
		greenLED.setState(false);

	}

}

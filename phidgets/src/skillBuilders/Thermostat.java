package skillBuilders;

import com.phidget22.*;

public class Thermostat 
{

	public static void main(String[] args) throws Exception
	{
		boolean rCheck = false, gCheck = false;
		float outTimer = 0.00f;
		int setTemp = 21;
		
		TemperatureSensor tempSensor = new TemperatureSensor();
		DigitalInput rButton = new DigitalInput();
		DigitalOutput rLED = new DigitalOutput();
		DigitalInput gButton = new DigitalInput();
		DigitalOutput gLED = new DigitalOutput();
		
		rButton.setHubPort(0);
		rButton.setIsHubPortDevice(true);
		rLED.setHubPort(1);
		rLED.setIsHubPortDevice(true);
		gButton.setHubPort(5);
		gButton.setIsHubPortDevice(true);
		gLED.setHubPort(4);
		gLED.setIsHubPortDevice(true);//
		
		tempSensor.open(1000);
		rButton.open(1000);
		rLED.open(1000);
		gButton.open(1000);
		gLED.open(1000);
		
		while(true)
		{
			if(rCheck != rButton.getState())
			{
				if(rButton.getState())
				{
					setTemp--;
				}
				
				rCheck = rButton.getState();
			}
			
			if(gCheck != gButton.getState())
			{
				if(gButton.getState())
				{
					setTemp++;
				}
				
				gCheck = gButton.getState();
			}
			
			if(tempSensor.getTemperature() <= (setTemp + 2) || tempSensor.getTemperature() >= (setTemp - 2))
			{
				gLED.setState(true);
				rLED.setState(false);
			}
			
			if(tempSensor.getTemperature() > (setTemp + 2) || tempSensor.getTemperature() < (setTemp - 2))
			{
				rLED.setState(true);
				gLED.setState(false);
			}
			
			if(outTimer == 0)
			{
				System.out.println("Set temperature: " + setTemp + "˚C");
				System.out.println("Current temperature: " + tempSensor.getTemperature() + "˚C");
				
				outTimer = 10.00f;
			}
			
			Thread.sleep(50);
			
			outTimer = (float) (outTimer - 0.05);
			
			outTimer = (float) (Math.round(outTimer * 100.0) / 100.0);
		}

	}

}

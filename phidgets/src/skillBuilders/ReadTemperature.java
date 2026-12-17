package skillBuilders;

import java.text.DecimalFormat;
import com.phidget22.*;

public class ReadTemperature 
{

	public static void main(String[] args) throws Exception
	{
		//Create decimal format
		DecimalFormat df = new DecimalFormat("0.00");
		
		//Create TemperatureSensor input
		TemperatureSensor temperatureSensor = new TemperatureSensor();
		
		//Open temp sensor input
		temperatureSensor.open(1000);
		
		//Use temp sensor
		while(true) 
		{
			System.out.println("Temperature: " + temperatureSensor.getTemperature() + " °C" );
			System.out.println("Temperature: " + df.format((temperatureSensor.getTemperature() * 1.8) + 32) + " °F" );
			Thread.sleep(250);
		}

	}

}

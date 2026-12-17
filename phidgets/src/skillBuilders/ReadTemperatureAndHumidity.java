package skillBuilders;

import com.phidget22.*;

public class ReadTemperatureAndHumidity 
{

	public static void main(String[] args) throws Exception
	{
		//Create temperature sensor and humidity sensor inputs
		HumiditySensor humiditySensor = new HumiditySensor();
		TemperatureSensor temperatureSensor = new TemperatureSensor();
		
		//Open the connection from code to sensor
		humiditySensor.open(1000);
		temperatureSensor.open(1000);
		
		//Print out current humidity and temperature
		while(true)
		{
			if(temperatureSensor.getTemperature() > 21)
			{
				System.out.println("Temperature: " + temperatureSensor.getTemperature() + "°C");
			}
			else if(temperatureSensor.getTemperature() <= 21)
			{
				System.out.println("Room is too cold.");
			}
			
			if(humiditySensor.getHumidity() > 30)
			{
				System.out.println("Humidity: " + humiditySensor.getHumidity() + "%");
			}
			else if(humiditySensor.getHumidity() <= 30)
			{
				System.out.println("Humidity is low.");
			}
			
			Thread.sleep(500);
		}

	}

}

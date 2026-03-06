package log4j;

import java.util.logging.Logger;

import org.apache.log4j.PropertyConfigurator;

public class EnrollnmentLoges {
	
	public static Logger Log=Logger.getLogger("EnrollnmentLoges");
	
	
	public static void info(String Message)
	{
		PropertyConfigurator.configure("./Log4j.properties");
		Log.info(Message);
		
	}
	
	
	
	
}

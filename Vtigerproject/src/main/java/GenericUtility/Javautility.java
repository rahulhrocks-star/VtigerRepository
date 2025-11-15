package GenericUtility;

import java.time.LocalDateTime;
import java.util.Random;

public class Javautility { //contains Java Logic which is reusable
	
	public String getSystemTime() {
		
		return LocalDateTime.now().toString().replace(":", "-");
				
	}
	
	public int getRandomNumber( ) {
		Random ran=new Random();
		return ran.nextInt(1000);
		
	}

}

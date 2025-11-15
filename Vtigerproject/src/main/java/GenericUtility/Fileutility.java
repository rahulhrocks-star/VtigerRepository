package GenericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Author Rahul
 */

public class Fileutility {  //Every word in Class name should Start with Capital
	                        // File utility is for getting data from property file
	
	/**   // to get this type like / then star and enter
	 * This method is used to read data from property file
	 * @param key
	 * @return
	 * @throws IOException
	 */
	
	public String getDataFromProperty(String key) throws IOException {
		
		FileInputStream fis=new FileInputStream("./src/test/resources/TestData/Commondata.properties");
		Properties prop=new Properties();
		prop.load(fis);
		return prop.getProperty(key);
		
		
	}

}

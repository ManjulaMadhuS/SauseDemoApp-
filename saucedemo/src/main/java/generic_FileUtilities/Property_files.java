package generic_FileUtilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Property_files {
	
	public String  get_commonData(String key) throws IOException
	{
		FileInputStream fis= new FileInputStream("C:\\Users\\madhu\\OneDrive\\Desktop\\SauceDemo\\commonData.properties");
		Properties pobj = new Properties();
		pobj.load(fis);
		String data= pobj.getProperty(key);
		
   return data;
	}
}

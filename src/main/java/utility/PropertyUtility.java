package utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class PropertyUtility {
	
	private Properties properties = new Properties();;
	
	public PropertyUtility() throws Exception {
		try(FileInputStream fis = new FileInputStream(".\\src\\main\\resources\\config.properties")){
		
		properties.load(fis);
		fis.close();
		}
		catch(Exception e) {
			throw new RuntimeException("file not configured:" , e);
		}
	}
	
	public String getProperty(String key) throws Exception {
		System.out.println("Key = [" + key + "]");
		System.out.println(properties);
		return properties.getProperty(key);
	}

}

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
		String systemValue = System.getProperty(key);
		
		if(systemValue!=null && !systemValue.isBlank()) {
			System.out.println("Reading system property:" + key);
			return systemValue;
		}
		System.out.println("Reading config.properties:" + key);
		return properties.getProperty(key);
	}

}

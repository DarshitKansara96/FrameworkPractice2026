package utility;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import driverFactory.DriverFactory;

public class ScreenShotUtility {
	
	WebDriver driver = DriverFactory.getDriver();
	
	public String captureScreenshot(String screenshotName) throws Exception {
		
		SimpleDateFormat df = new SimpleDateFormat("yyyyMMdd_HHmmss");
		String date = df.format(new Date());
		
		File folder = new File(".//results//screenshots//");
		if(!folder.exists()) {
			folder.mkdirs();
		}
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(folder+"//"+screenshotName+"_"+date+ ".png");
		FileUtils.copyFile(src, dest);
		return dest.getAbsolutePath();
		
	}

}

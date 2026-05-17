package cbfx.web.Utils;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import OrangeH.Test.BaseClass;

public class ScreenShot extends BaseClass {

	public static void getScreenshot(WebDriver driver) throws IOException {
		//String projectPath = System.getProperty("user.dir");
        String dataFilePath = "C:\\JavaProject\\Test\\Screenshotim.png";
        System.out.println("dataFilePath"+dataFilePath);
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File desti=new File(dataFilePath);
		FileUtils.copyFile(src, desti);
		
	}

}

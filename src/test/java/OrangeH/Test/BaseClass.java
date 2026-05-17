package OrangeH.Test;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import cbfx.web.Utils.Reports;


public class BaseClass {
	public WebDriver driver=null;
	static Connection con;
	static Statement stmt;
	static ResultSet rs;
	static Properties prop=null;
	final static String filepath=".\\PropertiesConfig";
	static FileInputStream file;
	@Test
	public void setUp() {
		try {
		
			prop= new Properties();
			file = new FileInputStream(filepath);
			prop.load(file);

		}catch(Exception e) {
			System.out.println(e.toString());
		}
        String url=prop.getProperty("Url");
        String Browser =prop.getProperty("browser");
        if(Browser.equalsIgnoreCase("Chrome")) {
        	driver = new ChromeDriver();
        }else {
        	driver = new EdgeDriver();
        }
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get(url);
		// driver.quit();
		driver.close();
	}



	}



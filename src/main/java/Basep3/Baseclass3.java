package Basep3;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Baseclass3 
{
	//driver initalization/browser initalization/lanuch application/browser close and/BD connection

	public static String browser="chrome";
	public static String URL="https://www.fb.com";
	public static WebDriver driver;


	public static void browserInitalization() 
	{
		switch(browser)
		{
		case "chrome":
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
			
		       URL="https://www.fb.com";
				driver.get(URL);
		        break;
         case "IE":
			WebDriverManager.iedriver().setup();
			driver=new InternetExplorerDriver();
			driver.get(URL);
			break;
		
		}
	}
	public static void browser_close()
	{
		driver.close();
	}
	
	
}











package screenshot;

import java.io.File;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;



public class Facebook {
	
	public static void takescreenshot(WebDriver driver, String name) throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot) driver;

		String time = new SimpleDateFormat("ddMMyyyy_HHmmss").format(new Date());

		File src = ts.getScreenshotAs(OutputType.FILE);

		File dest = new File("C://screenshot//" + name + "_" + time + ".png");

		FileUtils.copyFile(src, dest);

		System.out.println(name + " Screenshot Taken");
	}



	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com");

		driver.manage().window().maximize();
		Thread.sleep(3000);
		takescreenshot(driver, " first screenshot");
		//user enter detail
		WebElement username = driver.findElement(By.xpath("//input[@name='email']"));
		username.sendKeys("kalyanimekala53@gmail.com");
		
		Thread.sleep(3000);
		takescreenshot(driver, " second screenshot");

		WebElement password = driver.findElement(By.xpath("//input[@name='pass']"));
		password.sendKeys("Vinod@4689");
		
		Thread.sleep(3000);
		takescreenshot(driver, " third screenshot");

		driver.findElement(By.xpath("//span[text()='Log in']")).click();

		
		Thread.sleep(3000);
		takescreenshot(driver, " fourth screenshot");

		System.out.println(" screen shot successfully");

		driver.close();



	}







}

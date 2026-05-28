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

public class Instagram {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.instagram.com");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		TakesScreenshot sc=(TakesScreenshot)driver;
		
		
		String time = new SimpleDateFormat("ddMMyyyy_HHmmss").format(new Date());
		File screenshotAs = sc.getScreenshotAs(OutputType.FILE);
		Thread.sleep(3000);

		File fs=new File("C://screenshot//img "+ time+ "_.png");
		FileUtils.copyFile(screenshotAs, fs);
		Thread.sleep(3000);
		
		
		WebElement username = driver.findElement(By.xpath("//input[@name='email']"));
		username.sendKeys("kalyanimekala53@gmail.com");
		
		WebElement password = driver.findElement(By.xpath("//input[@name='pass']"));
		password.sendKeys("Vinod@4689");
		
		driver.findElement(By.xpath("//span[text()='Log in']")).click();
		
//		File screenshotAs1 = sc.getScreenshotAs(OutputType.FILE);
//		Thread.sleep(3000);

		//File fs1=new File("C://screenshot//img "+ time+ "_.png");
		FileUtils.copyFile(screenshotAs, fs);
		Thread.sleep(3000);

		
		

		System.out.println("Screenshot successfully");
		Thread.sleep(3000);
		driver.close();

	}

}

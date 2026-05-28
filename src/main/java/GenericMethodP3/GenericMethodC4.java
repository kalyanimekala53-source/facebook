package GenericMethodP3;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import Basep3.Baseclass3;

public class GenericMethodC4 extends Baseclass3
{
	
	public static String captureScreenShot() throws IOException 
	{
		
		TakesScreenshot tc=(TakesScreenshot)driver;
		//we are Takescreenshot as interface and upcasting driver as TakesScreenshot.
			
		File scrfile=tc.getScreenshotAs(OutputType.FILE);
				
		File destfile=new File("C://screenshot//"+"ScreenCaptue"+System.currentTimeMillis()+".png");
		
		FileUtils.copyFile(scrfile, destfile);
			
		return destfile.getAbsolutePath();
	}	
	public static void sendkeys(String text,WebElement abc )
	{
		abc.sendKeys(text);
	}
	public static void click(WebElement xyz)
	{
		xyz.click();
	}
	public static void email(String emailid,WebElement ele)
	{
		ele.click();
	}
	public static String genteredvalue(WebElement ele)
	{
		return ele.getDomProperty("value");
	}
	public static void alerts_ok()
	{
		driver.switchTo().alert().accept();
	}
	public static void alerts_cancel()
	{
		driver.switchTo().alert().dismiss();
	}
	public static String alerts_gettext()
	
	{
		System.out.println("Hello......");
		
		return driver.switchTo().alert().getText();
	}
	public static void SelectBy_value(String value,WebElement ele)
	{
		Select obj=new Select(ele);
		obj.selectByValue(value);
	}

	public static void scrolldown(int x,int y)
	{    
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scroll(0,1000)");
		js.executeScript("window.scroll("+ x +","+ y +")");
	}

	public static void scrollToElement(WebElement element)
	{
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollInToView(true);", element);
	}
	public static void scrollToElementclick(WebElement element)
	{
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", element);
		element.click();
	}
		
	 public static void sendkeys(WebElement element,String text)
    {
    	JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].vlaue='"+ text+"';",element);
    }
    public static void MovetoElement(WebElement ele)
    { 
    	Actions act=new Actions(driver);
    	act.moveToElement(ele).build().perform();
    }
}
			
	
	

	


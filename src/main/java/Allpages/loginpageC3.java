package Allpages;

import org.openqa.selenium.By;


import Basep3.Baseclass3;

public class loginpageC3 extends Baseclass3
{
  public static By emailid=By.name("email");
  public static By passwordid=By.name("pass");
  public static By login=By.xpath("//span[text()='Log in']");
  public static By loginerrormessage=(By.xpath("//*[contains(text(),'incorrect')]"));
  public static void Enteremail(String email)
  {
	  driver.findElement(emailid).sendKeys(email);
  }
  public static void Enterpassword(String password)
  {
	  driver.findElement(passwordid).sendKeys(password);
  }
  public static void buttonlogin() throws InterruptedException  
  {
	  driver.findElement(login).click();
	  Thread.sleep(5000);
	  
	  
  }
  public static String usershouldbeabletoseetheerror()
  {
	  return driver.findElement(loginerrormessage).getText();
  }
  
}


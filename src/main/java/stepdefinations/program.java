
package stepdefinations;

import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class program 
{
	public static void login()
	{
		System.out.println("data");
	}
	public static void main(String[] args) 
	{
		String expectedresult="hello welcome to selenium";
		
		String actualresult="hello welcome to selenium";
        boolean result=false; //true
        
        SoftAssert sa=new SoftAssert();
		sa.assertEquals(actualresult,expectedresult,"both are not matching");
		sa.assertTrue(result,"it is not valid");
		
		login();
		
		//sa.assertAll();//print all failed message
		
        
       
        
        
        // Assert.assertEquals(expectedresult,actualresult,"both are not matching");
		//Assert.assertTrue(result, "it is not valid");//this called as hard assert
		
	}
}

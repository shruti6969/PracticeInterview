package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDemo {

	WebDriver driver;
	@BeforeClass
	void setup()
	{
		driver= new ChromeDriver();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  driver.get("https://www.saucedemo.com/");
		  driver.manage().window().maximize();
		
	}
	
	@Test(dataProvider="dp")
	void testlogin(String email, String paswd)
	{
		 driver.findElement(By.id("user-name")).sendKeys(email);
		  driver.findElement(By.id("password")).sendKeys(paswd);
		  driver.findElement(By.id("login-button")).click();
		 System.out.println(driver.getTitle());
	}
	
	
	@DataProvider(name="dp")
	Object[][] loginData()
	{
		Object data[][]= {
				{"standard_user","secret_sauce1"},
				{"locked_out_user","secret_sauce2"},
				{"problem_user","secret_sauce3"},
			{"performance_glitch_user","secret_sauce"}
				};
		return data;
				
	}
}

package Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class PracticeTestNG {
	
	WebDriver driver;
	
  @Test(priority=1)
  public void OpenUrl() {
	  
	  driver= new ChromeDriver();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  driver.get("https://www.saucedemo.com/");
	  driver.manage().window().maximize();

	  
  }
  
  @Test (priority=2)
  void LogoCheck()
  {
	  boolean status= driver.findElement(By.xpath("//div[@class='login_logo']")).isDisplayed();
	  System.out.println("logo status displayed " + status);
	  
  }
  
  @Test(priority=3)
  void LoginPage()
  {
	  driver.findElement(By.id("user-name")).sendKeys("standard_user");
	  driver.findElement(By.id("password")).sendKeys("secret_sauce");
	  driver.findElement(By.id("login-button")).click();
	 System.out.println(driver.getTitle());
  }
  
  @Test(priority=4)
  void Logout()
  {
	  driver.quit();
	  System.out.println("browser closes successfully");
  }
}

package Practice;

import org.testng.annotations.Test;

public class TestNGLunch {
	
	@Test(priority=1)
	void openApp()
	{
		System.out.println("opening application");
	}
	@Test(priority=2)
	void Login()
	{
		System.out.println("login");
	}
	
	

}

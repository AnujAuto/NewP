package mavenproject23rdJanday;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebDriverManagerDemo 
{
	WebDriver driver;
	@BeforeMethod
	public void setup()
	{
//		WebDriverManager.chromedriver().setup();
//		 driver = new ChromeDriver();
		
		WebDriverManager.edgedriver().setup();
		driver = new EdgeDriver();
		
		
	}
	
	@Test
	public void amazon()
	{
		driver.get("https://www.amazon.com/");
		System.out.println(driver.getTitle());
		driver.manage().window().maximize();
	}
	
	@AfterTest
	public void closedriver()
	{
		driver.close();
	}

	
}

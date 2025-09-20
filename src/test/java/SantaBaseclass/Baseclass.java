package SantaBaseclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pageclass.Santapage;

public class Baseclass {
	WebDriver driver;
	public Santapage santa;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://santamonicaedu.in/");
		driver.manage().window().maximize();
		
	}
	@BeforeMethod
	public void methods()
	{
		santa=new Santapage(driver);
	}

}

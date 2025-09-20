package pageclass;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;


public class Santapage {
	
	WebDriver driver;
	
	
	@FindBy(xpath = "//*[@id=\"menu-item-1128\"]")
	WebElement course;
	
	
	@FindBy(xpath = "//*[@id=\"menu-item-1797\"]/a")
	WebElement carrers;
	
	@FindBy(xpath = "//*[@id=\"menu-item-53\"]/a")
	WebElement about;
	
	@FindBy(xpath = "//*[@id=\"menu-item-82\"]/a")
	
	WebElement profile;
	
	public Santapage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	

	public void logopresent()
	{

		String title=driver.getPageSource();
		if(title.equals(title))
		{
			System.out.println("logo is present");
		}
		else {
			System.out.println("logo is not present");
		}
		
		
		
	}
	
	public void courseclick()
	{
		course.click();
		
		driver.navigate().back();
	}
	
	public void scrollfunction()
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,700)");
		carrers.click();
	}
	
	public void title()
	{
		String title=driver.getTitle();
		Assert.assertEquals(title, "Santamonica");
		}

	
}

package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

// Class made for reusing the constructor and Page factory in every class
public class BasePage {

	WebDriver driver;
	
	public BasePage(WebDriver driver)
	{
		this.driver=driver;

        //Intializing Page factory
		PageFactory.initElements(driver,this);
	}
}

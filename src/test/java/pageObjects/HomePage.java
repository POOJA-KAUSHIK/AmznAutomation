package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utilities.SelectDropdown;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
    @FindBy(xpath="//span[contains(text(),\"Account & Lists\")]")
    WebElement AccountsLink;

//    @FindBy(xpath="//a[@class='nav-action-signin-button']")
//    public WebElement SignInLink;

    @FindBy(xpath="//a[@data-nav-ref=\"nav_ya_signin\"]")
    WebElement SignInLink;

    public void clickAccountsLink()
    {
        AccountsLink.click();
    }

    public void clickSignIn()
    {
        SignInLink.click();
    }

}

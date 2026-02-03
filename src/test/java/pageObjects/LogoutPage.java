package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LogoutPage extends BasePage{

    @FindBy(xpath = "//a[@data-nav-role=\"signin\"]/following-sibling::button")
    WebElement AccountDropdown;

    @FindBy(id = "nav-item-signout")
    WebElement SignOut;

    public LogoutPage(WebDriver driver){
        super(driver);
    }
    public void clickOnAccountDropdown(){
        AccountDropdown.click();
    }

    public void signOut(){
        SignOut.click();
    }
}

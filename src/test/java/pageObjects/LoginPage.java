package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(id="ap_email_login")
	WebElement txtEmailAddress;

	@FindBy(id="ap_password")
	WebElement txtPassword;

	@FindBy(id = "continue")
	WebElement btnContinue;

    @FindBy(id = "signInSubmit")
    WebElement btnsignIn;

	public void setEmail(String email) {
		txtEmailAddress.sendKeys(email);
	}

    public void clickContinueBtn() {
        btnContinue.click();
    }

	public void setPassword(String pwd) {
		txtPassword.sendKeys(pwd);
	}

	public void clickbtnsignIn() {
        btnsignIn.click();
	}

}

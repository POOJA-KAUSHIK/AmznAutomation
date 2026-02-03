package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.LogoutPage;
import testBase.BaseClass;

import java.time.Duration;

public class LoginLogoutTest extends BaseClass{

    //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

    @BeforeMethod
	public void verify_login()
	{
//		logger.info("****** Startign TC_002_LoginTest *****");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
		//HomePage
		HomePage hp=new HomePage(driver);

        //Click on Sign in button to move to sign in page
        //wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class='nav-action-signin-button']")));

        hp.clickSignIn();

        //Login
		LoginPage lp=new LoginPage(driver);

        //Enter Email
		lp.setEmail(p.getProperty("Mob"));

        //Click on Continue Button
        lp.clickContinueBtn();

        //Enter Password
		lp.setPassword(p.getProperty("password"));

        //Click on Sign in button
		lp.clickbtnsignIn();

//		logger.info("****** Finished TC_002_LoginTest *****");
	}

    @AfterMethod
    public void Logout()
    {

        //LogoutPage
        LogoutPage logout = new LogoutPage(driver);
        logout.clickOnAccountDropdown();
        logout.signOut();
    }
	
}

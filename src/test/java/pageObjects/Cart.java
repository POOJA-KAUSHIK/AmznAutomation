package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Cart extends BasePage {

    @FindBy(xpath = "//a[contains(text(),'Go to Cart')]")
    WebElement Go_To_Cart_Button;

    @FindBy(xpath = "//h4/span/span[@class=\"a-truncate-cut\" and contains(text(), \"+searchTxt+\")]")
    WebElement item;

    @FindBy(xpath = "//input[@name=\"proceedToRetailCheckout\"]")
    WebElement proceedToBuyNow;

    //Constructor
    public Cart(WebDriver driver)
    {
        super(driver);
    }

    public void clickOnGoToCart(){
        Go_To_Cart_Button.click();
    }

    public boolean itemIsDisplayed(){
        return item.isDisplayed();
    }

    public void clickOnProceedToBuy(){
        proceedToBuyNow.click();
    }

}

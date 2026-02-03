package utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import pageObjects.BasePage;

public class SelectDropdown extends BasePage {

    public SelectDropdown(WebDriver driver)
    {
        super(driver);
    }
    public void selectValueFromDropdown(WebElement element, String value){
        Select select = new Select(element);
        select.selectByValue(value);
    }
}

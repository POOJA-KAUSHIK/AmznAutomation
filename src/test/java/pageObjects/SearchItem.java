package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utilities.SelectDropdown;

public class SearchItem extends SelectDropdown {

    public String searchTxt = "Men Wells Running Shoes";
    @FindBy(xpath = "//INPUT[@id=\"twotabsearchtextbox\"]")
    WebElement Inp_Search;

    @FindBy(id="nav-search-submit-button")
    WebElement Btn_Search;

//    @FindBy(xpath = "//a[@target='_blank']/h2[@aria-label='+ searchTxt +']")
//    WebElement itemLink;

    @FindBy(id="//a[@target=\"_blank\"]/h2[@aria-label=\"+searchTxt+\"]/ancestor::div[@data-cy=\"title-recipe\"]/following-sibling::div/descendant::button")
    WebElement Btn_addToCart;

    @FindBy(xpath = "atc-desktop-dropdown")
    WebElement Dropdown_Size;

    @FindBy(name="submit")
    WebElement Btn_addToCart2;

    public SearchItem(WebDriver driver)
    {
        super(driver);
    }
    public void enterInSearchBox(String data){
        Inp_Search.sendKeys(data);
    }

    public void clickOnSearchBtn(){
        Btn_Search.click();
    }

//    public void clickOnItemLink(){
//        itemLink.click();
//    }

    public void clickOnAddToCart(){
        Btn_addToCart.click();
    }

    public void selectSize(String size){

        selectValueFromDropdown(Dropdown_Size, size);
    }

    public void clickOnAddToCart2(){
        Btn_addToCart2.click();
    }
}

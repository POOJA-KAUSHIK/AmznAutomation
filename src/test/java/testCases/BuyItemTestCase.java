package testCases;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pageObjects.Cart;
import pageObjects.SearchItem;

public class BuyItemTestCase extends LoginLogoutTest {

    @Test
    public void buyItem(){
        //Login user
        verify_login();

        SoftAssert sa = new SoftAssert();

        //Search item
        SearchItem searchItem = new SearchItem(driver);
        searchItem.enterInSearchBox("Shoes");

        //Add item to cart
        searchItem.clickOnAddToCart();

        //select size
        searchItem.selectSize("7 UK");

        //Click on Add To Cart
        searchItem.clickOnAddToCart2();

        //Click on Go To Cart
        Cart cart = new Cart(driver);
        cart.clickOnGoToCart();

        //Verify that item is same as selected one


        sa.assertTrue(cart.itemIsDisplayed(), "Selected item is not correct or present");

        //Click on ProceedToBuy
        cart.clickOnProceedToBuy();

        //Click on Logout
        Logout();
    }
}

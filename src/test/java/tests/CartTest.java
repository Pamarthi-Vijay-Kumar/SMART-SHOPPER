package tests;

import config.Configuration;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;

public class CartTest extends Configuration {
    CartPage cp;

    @BeforeMethod
    public void initializePage() {
        cp = new CartPage(driver);
    }
    @Test
    public void cart(){
        cp.cart();
        cp.cartHead();
        cp.shop();
    }
    @Test
    public void shop(){
        cp.cart();
        cp.checkOut();
    }

}

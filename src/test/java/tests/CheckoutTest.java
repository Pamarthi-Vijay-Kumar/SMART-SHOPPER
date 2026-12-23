package tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutInformationPage;

public class CheckoutTest extends BaseTest{
    CheckoutInformationPage ci;
    CartPage cp;
    @BeforeMethod
    public void initializePage() {
        ci = new CheckoutInformationPage(driver);
        cp= new CartPage(driver);
    }

    @Test
    public void checkout(){
        cp.cart();
        cp.checkOut();
        ci.invalidNxt();
        ci.enterDetails("Pamarthi","Vijay Kumar","521230");
    }
}

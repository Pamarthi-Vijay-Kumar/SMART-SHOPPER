package tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutInformationPage;
import pages.CheckoutOverviewPage;

public class CheckoutTest extends BaseTest{
    CheckoutInformationPage ci;
    CartPage cp;
    CheckoutOverviewPage co;

    @BeforeMethod
    public void initializePage() {
        ci = new CheckoutInformationPage(driver);
        cp= new CartPage(driver);
        co=new CheckoutOverviewPage(driver);
    }

    @Test
    public void checkoutInfo(){
        cp.cart();
        cp.checkOut();
        ci.printHeader();
        ci.invalidNxt();
        ci.enterDetails("Pamarthi","Vijay Kumar","521230");
    }

    @Test
    public void checkoutOver(){
        cp.cart();
        cp.checkOut();
        ci.enterDetails("Pamarthi","Vijay Kumar","521230");
        co.printHeader();
        co.displayBill();
        co.finsh();
    }

}

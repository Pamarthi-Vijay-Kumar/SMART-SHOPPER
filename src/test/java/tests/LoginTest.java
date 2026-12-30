package tests;

import config.Configuration;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends Configuration {

    LoginPage lp;
    @BeforeMethod
    public void initilalize(){
        lp=new LoginPage(driver);
    }
    @Test
    public void loginTest(){
        lp.enterUsername("standard_user");
        lp.enterPassword("secret_sauce");
        lp.clickLogin();
        Assert.assertEquals(lp.url(),"https://www.saucedemo.com/inventory.html");
    }
    @Test
    public void invalidCredentials(){
        lp.enterUsername("vijay");
        lp.enterPassword("password");
        lp.clickLogin();
        lp.getErrorMessage();
    }
}

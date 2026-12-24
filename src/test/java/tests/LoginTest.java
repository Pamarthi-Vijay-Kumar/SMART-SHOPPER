package tests;

import config.Configuration;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends Configuration {

    @Test
    public void loginTest(){
        LoginPage lp=new LoginPage(driver);
        lp.enterUsername("standard_user");
        lp.enterPassword("secret_sauce");
        lp.clickLogin();
        lp.accept();
    }

}

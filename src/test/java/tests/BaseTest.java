package tests;
import config.Configuration;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import pages.LoginPage;

public class BaseTest extends Configuration {

    @BeforeMethod
    public void loginSetup() {
        LoginPage lp=new LoginPage(driver);
        lp.enterUsername("visual_user");
        lp.enterPassword("secret_sauce");
        lp.clickLogin();
        lp.accept();
    }
}
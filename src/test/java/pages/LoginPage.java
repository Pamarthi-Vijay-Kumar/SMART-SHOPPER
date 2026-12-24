package pages;

import extensions.CommonExtensions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    WebDriver driver;
    private By txtusername=By.id("user-name");
    private By txtpassword=By.id("password");
    private By btnLogin=By.id("login-button");
    private By lblErrorMessage =By.cssSelector("[data-test='error']");
    private By btnErrorClose = By.cssSelector(".error-button");
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
    public void enterUsername(String username)
    {
        CommonExtensions.enter(driver,txtusername,username);
    }
    public void enterPassword(String password)
    {

        CommonExtensions.enter(driver, txtpassword, password);
    }
    public void clickLogin()
    {

        CommonExtensions.click(driver, btnLogin);
    }
    public void login(String username,String password)
    {
        enterUsername(username);
        enterPassword(password);
        clickLogin();

    }
    public void accept(){
        CommonExtensions.acceptAllert(driver);
    }
    public String getErrorMessage()
    {

        WebElement error = CommonExtensions.visible(driver, lblErrorMessage);
        return error.getText();
    }
    public void closeErrorMessage()
    {

        CommonExtensions.click(driver, btnErrorClose);
    }
}



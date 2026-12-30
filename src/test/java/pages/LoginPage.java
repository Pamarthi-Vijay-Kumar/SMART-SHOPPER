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
    private By lblErrorMessage =By.xpath("//h3[contains(text(),'Epic sadface: Username and password do not match a')]");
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
    public String url(){
        return CommonExtensions.geturl(driver);
    }
    public void getErrorMessage()
    {

        String error = CommonExtensions.print(driver, lblErrorMessage);
        if(error.equals("Epic sadface: Username and password do not match any user in this service")){
            closeErrorMessage();
        }
        System.out.println("Enter Valid Credentials");
    }
    public void closeErrorMessage()
    {

        CommonExtensions.click(driver, btnErrorClose);
    }
}



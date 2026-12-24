package pages;

import extensions.CommonExtensions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OrderCompletePage {
    WebDriver driver;
    private By lblCompleteTitle= By.className("secret_sauce");
    private By lblConfirmationMessage=By.className("complete-text");
    private By imgConfirmation=By.className("pony_express");
    private By btnBackHome=By.className("btn btn_primary btn_small");
    public OrderCompletePage(WebDriver driver)
    {
        this.driver=driver;
    }
    public String getCompleteTitle(){
        WebElement title= CommonExtensions.visible(driver,lblCompleteTitle);
        return title.getText();
    }
    public String getConfirmationMessage(){
        WebElement message = CommonExtensions.visible(driver, lblConfirmationMessage);
        return message.getText();
    }
    public boolean  isConfirmationImageDisplayed()
    {
        return CommonExtensions.visible(driver,imgConfirmation).isDisplayed();
    }
    public void clickBackHome() {
        CommonExtensions.click(driver, btnBackHome);
    }
}

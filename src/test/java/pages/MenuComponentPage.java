package pages;

import extensions.CommonExtensions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MenuComponentPage {
    WebDriver driver;
    private By btnmenu=By.id("react-burger-menu-btn");
    private By  btnCloseMenu = By.id("react-burger-cross-btn");
    private By lnkAllItems = By.id("inventory_sidebar_link");
    private By lnkAbout = By.id("about_sidebar_link");
    private By lnkLogout = By.id("logout_sidebar_link");
    private By lnkResetAppState = By.id("reset_sidebar_link");
    public MenuComponentPage(WebDriver driver)
  {
      this.driver=driver;
  }
    public void openMenu()
{
    CommonExtensions.click(driver,btnmenu);
}
    public void CloseMenu()
{
    CommonExtensions.click(driver,btnCloseMenu);
}
    public void clickAllItems()
{
    CommonExtensions.click(driver,lnkAllItems);
}
    public void clickAbout()
{
    CommonExtensions.click(driver,lnkAbout);
}
    public void logout()
{
    CommonExtensions.click(driver,lnkLogout);
}
    public void resetAppState()
{
    CommonExtensions.click(driver,lnkResetAppState);
}
}

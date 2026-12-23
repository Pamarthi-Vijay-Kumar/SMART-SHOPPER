package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    WebDriver driver;
    public CartPage(WebDriver driver)
    {
        this.driver=driver;
    }
    //By cartlogo=By.xpath("//*[@id=\"shopping_cart_container\"]/a");
    By carttitle=By.xpath("//*[@id=\"header_container\"]/div[2]/span");
    By Qunatity=By.xpath("//*[@id=\"cart_contents_container\"]/div/div[1]/div[1]");
    //By QuantityHead=By.xpath("//*[@id=\"cart_contents_container\"]/div/div[1]/div[3]/div[1]");
    //By Description=By.xpath("//*[@id=\"cart_contents_container\"]/div/div[1]/div[2]");
    By ProductName=By.xpath("//*[@id=\"item_4_title_link\"]/div");
    //By ProducrDescription=By.xpath("//*[@id=\"cart_contents_container\"]/div/div[1]/div[3]/div[2]/div[1]");
    By ProductPrice=By.xpath("//*[@id=\"cart_contents_container\"]/div/div[1]/div[3]/div[2]/div[2]/div");
    By ProductRemove=By.xpath("//*[@id=\"remove-sauce-labs-backpack\"]");
    By ContinueShopping=By.xpath("//*[@id=\"continue-shopping\"]");
    By Checkout=By.xpath("//*[@id=\"checkout\"]");

    public void cart()
    {
        //return driver.findElement(cartLogo).isDisplayed();
        return driver.findElement(carttitle).getText();
        return driver.findElement(Quantity).getText();
        //return driver.findElement(Description).getText();
        //return driver.findElement(QuantityHead).getText();
        return driver.findElement(ProductName).getText();
        return driver.findElement(ProductPrice).getText();
        //return driver.findElement(ProductDescription).getText();

        CommonExtensions.click(driver,ProductRemove);
        CommonExtensions.click(driver,ContinueShopping);
        CommonExtensions.click(driver,Checkout);
    }
}

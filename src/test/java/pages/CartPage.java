package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    WebDriver driver;
    public CartPage(WebDriver driver)
    {
        this.driver=driver;
    }
    By cartlogo=By.xpath("//*[@id=\"shopping_cart_container\"]/a");
    By carttitle=By.xpath("//*[@id=\"header_container\"]/div[2]/span");
    By Qunatity=By.xpath("//*[@id=\"cart_contents_container\"]/div/div[1]/div[1]");
    By Description=By.xpath("//*[@id=\"cart_contents_container\"]/div/div[1]/div[2]");
    By ProductName=By.xpath("//*[@id=\"item_4_title_link\"]/div");
    By ProducrDescription=By.xpath("//*[@id=\"cart_contents_container\"]/div/div[1]/div[3]/div[2]/div[1]");
    By ProductPrice=By.xpath("//*[@id=\"cart_contents_container\"]/div/div[1]/div[3]/div[2]/div[2]/div");
    By ProductRemove=By.xpath("//*[@id=\"remove-sauce-labs-backpack\"]");
    By ContinueShopping=By.xpath("//*[@id=\"continue-shopping\"]");
    By Checkout=By.xpath("//*[@id=\"checkout\"]");
    public void cartDetails() {

        System.out.println("Cart Title: " +
                CommonExtensions.print(driver, cartTitle));

        System.out.println("Quantity: " +
                CommonExtensions.print(driver, quantity));

        System.out.println("Description: " +
                CommonExtensions.print(driver, description));

        System.out.println("Product Name: " +
                CommonExtensions.print(driver, productName));

        System.out.println("Product Description: " +
                CommonExtensions.print(driver, productDescription));

        System.out.println("Product Price: " +
                CommonExtensions.print(driver, productPrice));

        CommonExtensions.click(driver, productRemove);

        CommonExtensions.click(driver, continueShopping);

        // Uncomment when you want to proceed to checkout
        // CommonExtensions.click(driver, checkout
    }
}

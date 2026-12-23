package pages;
import extensions.CommonExtensions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    WebDriver driver;
    public CartPage(WebDriver driver)
    {
        this.driver=driver;
    }
    private By btncart=By.className("shopping_cart_link");
    private By header=By.xpath("//div[@class='header_secondary_container']");
    private By cartitems=By.xpath("(//div[@class='cart_item_label'])");
    private By conshop=By.xpath("//button[@id='continue-shopping']");
    private By checkoutbtn=By.xpath("//button[@id='checkout']");
    private By removebtn=By.xpath("//button[@id='remove-sauce-labs-bolt-t-shirt']");
    private By details=By.xpath("//div[normalize-space()='Sauce Labs Bolt T-Shirt']");

    public void cart(){
        CommonExtensions.click(driver,btncart);
    }
    public void itemRemove(){
        CommonExtensions.click(driver,removebtn);
    }
    public void cartDisplay(){
        CommonExtensions.Display(CommonExtensions.list(driver,cartitems));
    }
    public void cartHead(){
        System.out.println("The Heading of Cart"+CommonExtensions.print(driver,header));
    }
    public ProductPage shop(){
        CommonExtensions.click(driver,conshop);
        return new ProductPage(driver);
    }
    public CheckoutInformationPage checkOut(){
        CommonExtensions.click(driver,checkoutbtn);
        return new CheckoutInformationPage(driver);
    }
    public ProductDetalisPage productdetails(){
        CommonExtensions.click(driver,details);
        return new ProductDetalisPage(driver);
    }
}

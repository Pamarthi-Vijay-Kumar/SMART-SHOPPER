package pages;

import extensions.CommonExtensions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetalisPage {
    private WebDriver driver;
    public ProductDetalisPage(WebDriver driver){
        this.driver=driver;
    }
    By goto_product_btn= By.xpath("//*[@id=\"back-to-products\"]");

    By product_name=By.xpath("//*[@id=\"inventory_item_container\"]/div/div/div[2]/div[1]");

    By product_discription=By.cssSelector(".inventory_details_desc.large_size");

    By product_price=By.cssSelector(".inventory_details_price");

    By add_to_cart_btn=By.cssSelector("#add-to-cart");

    By remove_btn=By.cssSelector("#remove");

    By go_to_cart=By.cssSelector("a[aria-label='Cart, 1 items']");

    //add-to-cart-function
    public void add_to_cart()
    {
        CommonExtensions.click(driver,add_to_cart_btn);
    }

    //remove-function
    public void remove()
    {
        CommonExtensions.click(driver,remove_btn);
    }

    //back-to-products-page
    public void back_to_products_page()
    {
        CommonExtensions.click(driver,goto_product_btn);
    }

    //display-product name
    public void display_product_name()
    {
        CommonExtensions.print(driver,product_name);
    }

    //display-product discription
    public void display_product_discription()
    {
        CommonExtensions.print(driver,product_discription);
    }

    //display-product name
    public void display_product_price()
    {
        CommonExtensions.print(driver,product_price);
    }

    //go-to-cart
    public void goto_cart()
    {
        CommonExtensions.print(driver,go_to_cart);
    }

}

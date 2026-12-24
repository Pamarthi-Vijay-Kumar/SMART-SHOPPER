package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class ProductPage
{
    private WebDriver driver;

    List<WebElement> products;
    WebElement filterDD;

    public ProductPage(WebDriver driver)
    {

        this.driver=driver;

        products=driver.findElements(By.className("inventory_item"));
        filterDD=driver.findElement(By.xpath("//*[@id='header_container']/div[2]/div/span/select"));
    }





    Select select = new Select(filterDD);

    public void filterByIndex(int index)
    {
        select.selectByIndex(index);
    }
    public void filterByVisibleText(String text)
    {
        select.selectByVisibleText(text);
    }
    public void filterByValue(String text)
    {
        select.selectByValue(text);
    }

    public void perform_add_to_cart(String product_name)
    {
        for (WebElement product : products) {
            // Product name
            String name = product.findElement(
                    By.className("inventory_item_name")
            ).getText();

            // Product description
            String description = product.findElement(
                    By.className("inventory_item_desc")
            ).getText();

            // Product price
            String price = product.findElement(
                    By.className("inventory_item_price")
            ).getText();

            WebElement add_to_cart = driver.findElement(By.className("btn btn_primary btn_small btn_inventory "));

            if(name.equals(product_name))
            {
                add_to_cart.click();
            }

        }
    }

    public void eneter_product_name(String product_name) {
        for (WebElement product : products) {


            // Product name
            String name = product.findElement(
                    By.className("inventory_item_name")
            ).getText();

            // Product description
            String description = product.findElement(
                    By.className("inventory_item_desc")
            ).getText();

            // Product price
            String price = product.findElement(
                    By.className("inventory_item_price")
            ).getText();

            WebElement add_to_cart = driver.findElement(By.className("btn btn_primary btn_small btn_inventory "));

            if(name.equals(product_name)) {
                System.out.println("Name: " + name);
                System.out.println("Description: " + description);
                System.out.println("Price: " + price);
            }

        }
    }

    public void display_title()
    {
        System.out.println(driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[1]/div[2]/div")));
    }

}


package pages;

import extensions.CommonExtensions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class ProductPage {

    private WebDriver driver;
    List<WebElement> products;
    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By productsLocator = By.className("inventory_item");
    private By filterLocator = By.className("product_sort_container");
    private By productNameLocator = By.className("inventory_item_name");
    private By productDescriptionLocator = By.className("inventory_item_desc");
    private By productPriceLocator = By.className("inventory_item_price");
    private By addToCartLocator = By.className("btn_inventory");
    private By pageTitleLocator = By.className("title");
    private By clicklnk=By.xpath("//div[normalize-space()='Sauce Labs Backpack']");
    // Filter dropdown
    public void filterByIndex(int index) {
        WebElement filterDD = driver.findElement(filterLocator);
        Select select = new Select(filterDD);
        select.selectByIndex(index);
    }

    public void filterByVisibleText(String text) {
        WebElement filterDD = driver.findElement(filterLocator);
        Select select = new Select(filterDD);
        select.selectByVisibleText(text);
    }

    public void filterByValue(String value) {
        WebElement filterDD = driver.findElement(filterLocator);
        Select select = new Select(filterDD);
        select.selectByValue(value);
    }
    public void clickpdetails(){
        CommonExtensions.click2(products.get(2));
    }

    // Add a particular product to cart
    public void perform_add_to_cart(String product_name) {

        products =
                driver.findElements(productsLocator);

        for (WebElement product : products) {

            String name = product.findElement(productNameLocator).getText();

            if (name.equals(product_name)) {

                WebElement addToCart =
                        product.findElement(addToCartLocator);

                addToCart.click();

                return;
            }
        }

        System.out.println("Product not found: " + product_name);
    }

    // Display details of a particular product
    public void enter_product_name(String product_name) {

        List<WebElement> products =
                driver.findElements(productsLocator);

        for (WebElement product : products) {

            String name = product.findElement(productNameLocator).getText();

            if (name.equals(product_name)) {

                String description =
                        product.findElement(productDescriptionLocator).getText();

                String price =
                        product.findElement(productPriceLocator).getText();

                System.out.println("Name: " + name);
                System.out.println("Description: " + description);
                System.out.println("Price: " + price);

                return;
            }
        }

        System.out.println("Product not found: " + product_name);
    }

    // Display page title
    public void display_title() {
        System.out.println("Page Title: " + CommonExtensions.print(driver,pageTitleLocator));
    }
}

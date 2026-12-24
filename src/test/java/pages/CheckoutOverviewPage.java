package pages;

import extensions.CommonExtensions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutOverviewPage {
    private WebDriver driver;
    public CheckoutOverviewPage(WebDriver driver){
        this.driver=driver;
    }

    private By header=By.xpath("//div[@class='header_secondary_container']");
    private By listprdct=By.xpath("(//div[@class='cart_item_label'])");
    private By txt1=By.xpath("//div[normalize-space()='Payment Information:']");
    private By txt2=By.cssSelector("div[data-test='payment-info-value']");
    private By txt3=By.cssSelector("div[data-test='shipping-info-label']");
    private By txt4=By.cssSelector("div[data-test='shipping-info-value']");
    private By txt5=By.cssSelector("div[data-test='total-info-label']");
    private By txt6=By.cssSelector(".summary_subtotal_label");
    private By tax=By.cssSelector(".summary_tax_label");
    private By total=By.cssSelector(".summary_total_label");

    private By finishbtn=By.xpath("//button[@id='finish']");

    public void printHeader(){
        System.out.println("-----------------------------------");
        System.out.println("Heading of the Page"+CommonExtensions.print(driver,header));
        System.out.println("-----------------------------------");
    }
    public void displayItems(){
        CommonExtensions.Display(CommonExtensions.list(driver,listprdct));
    }
    public void displayBill(){
        System.out.println();
        System.out.println("-----------------------------------");
        System.out.println("-----------------------------------");
        System.out.println(CommonExtensions.print(driver,txt1));
        System.out.println(CommonExtensions.print(driver,txt2));
        System.out.println(CommonExtensions.print(driver,txt3));
        System.out.println(CommonExtensions.print(driver,txt4));
        System.out.println(CommonExtensions.print(driver,txt5));
        System.out.println(CommonExtensions.print(driver,txt6));
        System.out.println(CommonExtensions.print(driver,tax));
        System.out.println(CommonExtensions.print(driver,total));
        System.out.println("-----------------------------------");
    }
    public void finsh(){
        CommonExtensions.click(driver,finishbtn);
    }

}

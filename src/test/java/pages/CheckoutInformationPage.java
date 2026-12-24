package pages;

import extensions.CommonExtensions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutInformationPage {
    private WebDriver driver;
    public CheckoutInformationPage(WebDriver driver){
        this.driver=driver;
    }

    private By header=By.xpath("//div[@class='header_secondary_container']");
    private By cancel=By.xpath("//button[@id='cancel']");
    private By contin=By.xpath("//input[@id='continue']");
    private By fname=By.xpath("//input[@id='first-name']");
    private By lname=By.xpath("//input[@id='last-name']");
    private By pincode=By.xpath("//input[@id='postal-code']");
    private By error=By.xpath("//h3[normalize-space()='Error: First Name is required']");
    private By clear=By.xpath("//button[@aria-label='Dismiss error']//*[name()='svg']//*[name()='path' and contains(@fill,'currentCol')]");

    public void printHeader(){
        System.out.println("The Header is : "+ CommonExtensions.print(driver,header));
    }
    public CartPage backToCart(){
        CommonExtensions.click(driver,cancel);
        return new CartPage(driver);
    }
    public CheckoutOverviewPage enterDetails(String first,String last,String zip){
        CommonExtensions.enter(driver,fname,first);
        CommonExtensions.enter(driver,lname,last);
        CommonExtensions.enter(driver,pincode,zip);
        CommonExtensions.click(driver,contin);
        return new CheckoutOverviewPage(driver);
    }
    public void invalidNxt(){
        CommonExtensions.click(driver,contin);
        String str=CommonExtensions.print(driver,error);
        System.out.println(str);
        if(str.equals("Error: First Name is required")){

            CommonExtensions.click(driver,clear);
        }
        else {
            System.out.println("Not Equals");
        }
    }

}

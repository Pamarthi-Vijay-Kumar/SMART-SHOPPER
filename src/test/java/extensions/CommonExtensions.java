package extensions;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CommonExtensions {

    private static WebDriverWait wait(WebDriver driver) {

        return new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public static WebElement visible(WebDriver driver, By locator) {
        return wait(driver).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static void enter(WebDriver driver, By locator, String value) {
        WebElement element = visible(driver, locator);
        element.clear();
        element.sendKeys(value);
    }
    public static List<WebElement> list(WebDriver driver, By locator) {
        wait(driver).until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
        return driver.findElements(locator);
    }
    public static String geturl(WebDriver driver){
        return driver.getCurrentUrl();
    }
    public static void click(WebDriver driver, By locator) {
        wait(driver).until(ExpectedConditions.elementToBeClickable(locator)).click();
    }
    public static void click2(WebElement ele){
        ele.click();
    }
    public static String print(WebDriver driver,By locator){
        return wait(driver).until(ExpectedConditions.elementToBeClickable(locator)).getText();
    }
    public static void select(WebDriver driver, By locator, String value) {
        Select dropdown = new Select(visible(driver, locator));
        dropdown.selectByVisibleText(value);
    }
    public static void Display(List<WebElement> list){
        for(WebElement ele : list){
            System.out.println(ele.getText());
        }
    }
    public static void displayTable(WebDriver driver, By locator) {
        List<WebElement> rows = driver.findElements(locator);
        for (WebElement row : rows) {
            List<WebElement> columns = row.findElements(By.xpath("./th | ./td"));

            for (WebElement column : columns) {
                System.out.print(column.getText() + "\t");
            }
            System.out.println();
        }
    }
    public static List<WebElement> getAll(WebDriver driver, By locator) {
        return driver.findElements(locator);
    }

    public static int count(WebDriver driver, By locator) {
        return driver.findElements(locator).size();
    }

    public static void checkElements(WebDriver driver, By locator) {
        int size = count(driver, locator);

        if (size == 0) {
            System.out.println("Zero elements found");
        }
        else if (size == 1) {
            System.out.println("One element found");
        }
        else {
            System.out.println("Multiple elements found: " + size);
        }
    }

    public static void waitAndClick(WebDriver driver, By locator) {
        wait(driver).until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    public static void refreshElement(WebDriver driver, By locator) {
        WebElement element = visible(driver, locator);
        System.out.println(element.getText());
    }
    public static void acceptAllert(WebDriver driver){
        wait(driver).until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
    }
}

# SMART-SHOPPER

# Extensions / CommonExtensions

The `CommonExtensions` class contains reusable Selenium WebDriver methods to reduce code duplication and simplify automation scripts.

All methods are static, so we can directly invoke them using the class name without creating an object.

## 1. Enter Text into Fields

Used to clear an existing value and enter new text into an input field.

```java
CommonExtensions.enter(driver, locator, value);
```

## 2. Get Visible WebElement

Used to wait until an element becomes visible and return the WebElement.

```java
WebElement element = CommonExtensions.visible(driver, locator);
```

## 3. Get List of WebElements

Used to wait until all matching elements are present and return them as a List.

```java
List<WebElement> elements = CommonExtensions.list(driver, locator);
```

## 4. Click Element

Used to wait until an element is clickable and perform a click operation.

```java
CommonExtensions.click(driver, locator);
```

## 5. Print Element Text

Used to wait until an element is clickable and retrieve its text.

```java
String text = CommonExtensions.print(driver, locator);
System.out.println(text);
```

## 6. Select Dropdown Value

Used to select an option from a dropdown using its visible text.

```java
CommonExtensions.select(driver, locator, value);
```

## 7. Display List of WebElements

Used to iterate through a list of WebElements and print their text.

```java
List<WebElement> elements = CommonExtensions.getAll(driver, locator);

CommonExtensions.Display(elements);
```

## 8. Display Web Table

Used to retrieve and print all rows and columns of a web table.

```java
CommonExtensions.displayTable(driver, locator);
```

**Example locator:**

```java
By locator = By.xpath("//table//tr");
```

## 9. Get All WebElements

Used to retrieve all matching WebElements without applying an explicit wait.

```java
List<WebElement> elements = CommonExtensions.getAll(driver, locator);
```

## 10. Count WebElements

Used to count the number of elements matching the given locator.

```java
int count = CommonExtensions.count(driver, locator);

System.out.println(count);
```

## 11. Check Elements

Used to check whether zero, one, or multiple elements are found.

```java
CommonExtensions.checkElements(driver, locator);
```

**Output examples:**

- Zero elements found
- One element found
- Multiple elements found: 5

## 12. Wait and Click

Used to explicitly wait until an element becomes clickable and then click it.

```java
CommonExtensions.waitAndClick(driver, locator);
```

## 13. Refresh Element (Print Text)

Used to wait until an element becomes visible and retrieve its current text.

```java
CommonExtensions.refreshElement(driver, locator);
```

---

## Common Imports

Add the following imports wherever required:

```java
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;
import extensions.CommonExtensions;
```

## Usage Example

```java
By username = By.id("username");
By password = By.id("password");
By login = By.id("login");

CommonExtensions.enter(driver, username, "admin");
CommonExtensions.enter(driver, password, "admin123");
CommonExtensions.click(driver, login);
```

## Advantages

1. Code reusability.
2. Reduces code duplication.
3. Easy maintenance.
4. Centralized explicit wait implementation.
5. Improves readability.
6. Simplifies Selenium automation scripts.

**Note:** All methods are static. Therefore, we can call them directly using `CommonExtensions` without creating an object.

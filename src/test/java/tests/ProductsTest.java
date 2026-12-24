package tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.ProductPage;

public class ProductsTest extends BaseTest{
    ProductPage pp;
    @BeforeMethod
    public void initialize(){
        pp=new ProductPage(driver);
    }
    @Test
    public void display(){
        pp.display_title();
    }
}

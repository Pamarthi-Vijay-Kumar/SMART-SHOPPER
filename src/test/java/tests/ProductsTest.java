package tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.ProductDetalisPage;
import pages.ProductPage;

public class ProductsTest extends BaseTest{
    ProductPage pp;
    ProductDetalisPage pd;
    @BeforeMethod
    public void initialize(){

        pp=new ProductPage(driver);
        pd=new ProductDetalisPage(driver);
    }
    @Test
    public void display(){
        pp.display_title();
    }


}

package automacao;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductsPage;

public class Teste_9 extends BaseTest {

    @Test
    public void testSearchProduct() {
        HomePage home = new HomePage(driver);
        home.clickProducts();

        ProductsPage prod = new ProductsPage(driver);
        prod.search("dress");

        Assert.assertTrue(driver.getPageSource().contains("SEARCHED PRODUCTS"));
    }
}
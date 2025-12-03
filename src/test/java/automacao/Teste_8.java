package automacao;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

public class Teste_8 extends BaseTest {

    @Test
    public void testProducts() {
        HomePage home = new HomePage(driver);
        home.clickProducts();

        Assert.assertTrue(driver.getPageSource().contains("ALL PRODUCTS"));
    }
}
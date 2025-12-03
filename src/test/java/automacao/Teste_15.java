package automacao;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SignupLoginPage;

public class Teste_15 extends BaseTest {

    @Test
    public void testPlaceOrder() {
        HomePage home = new HomePage(driver);
        home.clickSignupLogin();

        SignupLoginPage page = new SignupLoginPage(driver);
        page.signup("UserTeste", "userpedido@test.com");

        Assert.assertTrue(driver.getPageSource().contains("Enter Account Information"));
    }
}
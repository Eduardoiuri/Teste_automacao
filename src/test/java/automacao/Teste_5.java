package automacao;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SignupLoginPage;

public class Teste_5 extends BaseTest {

    @Test
    public void testExistingEmail() {
        HomePage home = new HomePage(driver);
        home.clickSignupLogin();

        SignupLoginPage page = new SignupLoginPage(driver);
        page.signup("TesteUsuario", "testuser123@test.com");

        Assert.assertTrue(driver.getPageSource().contains("Email Address already exist!"));
    }
}
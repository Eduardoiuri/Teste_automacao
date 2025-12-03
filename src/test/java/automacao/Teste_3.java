package automacao;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SignupLoginPage;

public class Teste_3 extends BaseTest {

    @Test
    public void testLoginIncorrect() {
        HomePage home = new HomePage(driver);
        home.clickSignupLogin();

        SignupLoginPage page = new SignupLoginPage(driver);
        page.login("email@errado.com", "senhaErrada");

        Assert.assertTrue(driver.getPageSource().contains("Your email or password is incorrect!"));
    }
}
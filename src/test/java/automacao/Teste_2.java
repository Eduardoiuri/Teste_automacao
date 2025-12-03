package automacao;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SignupLoginPage;

public class Teste_2 extends BaseTest {

    @Test
    public void testLoginCorrect() {
        HomePage home = new HomePage(driver);
        home.clickSignupLogin();

        SignupLoginPage page = new SignupLoginPage(driver);
        page.login("testuser123@test.com", "123456");

        Assert.assertTrue(driver.getPageSource().contains("Logged in as"));
    }
}
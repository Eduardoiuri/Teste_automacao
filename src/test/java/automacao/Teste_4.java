package automacao;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SignupLoginPage;

public class Teste_4 extends BaseTest {

    @Test
    public void testLogout() {
        HomePage home = new HomePage(driver);
        home.clickSignupLogin();

        SignupLoginPage page = new SignupLoginPage(driver);
        page.login("testuser123@test.com", "123456");

        // clicar em logout
        driver.findElement(By.xpath("//a[@href='/logout']")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
    }
}
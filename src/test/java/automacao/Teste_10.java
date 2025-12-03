package automacao;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Teste_10 extends BaseTest {

    @Test
    public void testSubscription() {
        // footer subscription
        try {
            driver.findElement(By.id("susbscribe_email")).sendKeys("iuri@test.com");
            driver.findElement(By.id("subscribe")).click();
        } catch (Exception e) {
            // se os ids mudarem, o teste pode falhar — ajuste o seletor se necessário
        }

        Assert.assertTrue(driver.getPageSource().contains("You have been successfully subscribed!") ||
                          driver.getPageSource().contains("Subscription successful"));
    }
}
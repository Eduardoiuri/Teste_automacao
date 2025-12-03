package automacao;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ContactUsPage;
import pages.HomePage;

public class Teste_6 extends BaseTest {

    @Test
    public void testContactForm() {
        HomePage home = new HomePage(driver);
        home.clickContactUs();

        ContactUsPage page = new ContactUsPage(driver);

        page.fillForm("Iuri", "iuri@test.com", "Teste", "Mensagem de teste");
        page.uploadFile("C:/temp/teste.txt");
        page.submitForm();

        // O site de testes mostra um alert em alguns fluxos; se for o caso, aceita-o
        try {
            driver.switchTo().alert().accept();
        } catch (Exception e) {
            // sem alert, segue
        }

        Assert.assertTrue(driver.getPageSource().contains("Success! Your details have been submitted successfully.") ||
                          driver.getPageSource().contains("Thanks for contacting us"));
    }
}
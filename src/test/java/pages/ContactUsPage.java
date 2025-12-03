package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class ContactUsPage {


WebDriver driver;


public ContactUsPage(WebDriver driver) {
this.driver = driver;
}


By name = By.name("name");
By email = By.name("email");
By subject = By.name("subject");
By message = By.name("message");
By upload = By.name("upload_file");
By submit = By.name("submit");


public void fillForm(String n, String e, String s, String m) {
driver.findElement(name).sendKeys(n);
driver.findElement(email).sendKeys(e);
driver.findElement(subject).sendKeys(s);
driver.findElement(message).sendKeys(m);
}


public void uploadFile(String filePath) {
driver.findElement(upload).sendKeys(filePath);
}


public void submitForm() {
driver.findElement(submit).click();
}
}
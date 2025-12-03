package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class SignupLoginPage {


WebDriver driver;


public SignupLoginPage(WebDriver driver) {
this.driver = driver;
}


By loginEmail = By.xpath("//input[@data-qa='login-email']");
By loginPassword = By.xpath("//input[@data-qa='login-password']");
By loginBtn = By.xpath("//button[@data-qa='login-button']");


By signupName = By.xpath("//input[@data-qa='signup-name']");
By signupEmail = By.xpath("//input[@data-qa='signup-email']");
By signupBtn = By.xpath("//button[@data-qa='signup-button']");


public void login(String email, String password) {
driver.findElement(loginEmail).sendKeys(email);
driver.findElement(loginPassword).sendKeys(password);
driver.findElement(loginBtn).click();
}


public void signup(String name, String email) {
driver.findElement(signupName).sendKeys(name);
driver.findElement(signupEmail).sendKeys(email);
driver.findElement(signupBtn).click();
}
}
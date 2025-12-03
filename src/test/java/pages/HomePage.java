package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class HomePage {
WebDriver driver;


public HomePage(WebDriver driver) {
this.driver = driver;
}


By signupLoginBtn = By.xpath("//a[@href='/login']");
By contactUsBtn = By.xpath("//a[@href='/contact_us']");
By productsBtn = By.xpath("//a[@href='/products']");
By testCasesBtn = By.xpath("//a[@href='/test_cases']");


public void clickSignupLogin() { driver.findElement(signupLoginBtn).click(); }
public void clickContactUs() { driver.findElement(contactUsBtn).click(); }
public void clickProducts() { driver.findElement(productsBtn).click(); }
public void clickTestCases() { driver.findElement(testCasesBtn).click(); }
}
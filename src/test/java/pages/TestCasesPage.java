package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class TestCasesPage {
WebDriver driver;


public TestCasesPage(WebDriver driver) {
this.driver = driver;
}


By title = By.xpath("//h2/b");


public String getTitle() {
return driver.findElement(title).getText();
}
}
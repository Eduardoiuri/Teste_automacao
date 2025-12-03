package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class ProductsPage {


WebDriver driver;


public ProductsPage(WebDriver driver) {
this.driver = driver;
}


By searchBox = By.id("search_product");
By searchBtn = By.id("submit_search");


public void search(String text) {
driver.findElement(searchBox).sendKeys(text);
driver.findElement(searchBtn).click();
}
}
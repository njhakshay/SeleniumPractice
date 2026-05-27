package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class GooglePage {
    private WebDriver driver;
    By searchbox = By.xpath("//textarea[@name='q']");
    By searchResults = By.xpath("//div[@role='presentation']//span[text()='selenium']");

    public GooglePage(WebDriver driver){
        this.driver=driver;

    }
    public List<WebElement> getserachResults(){
        return driver.findElements(searchResults);
    }

    public void searchWithKey(String key){
        driver.findElement(searchbox).sendKeys(key);
    }
}

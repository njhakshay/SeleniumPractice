package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class ProductPage {
    WebDriver driver;
    Select select;
    WebElement drop;
    private final By dropdown = By.className("product_sort_container");

    public ProductPage(WebDriver driver){
        this.driver = driver;
    }
        public WebElement getDropDownElements(){
            return driver.findElement(dropdown);
    }
    public void selectDropdown(String value){
        drop = driver.findElement(dropdown);
        select = new Select(drop);
        select.selectByVisibleText(value);
    }
    public String selectedText(){
        drop = driver.findElement(dropdown);
        select = new Select(drop);
        return select.getFirstSelectedOption().getText();
    }
}

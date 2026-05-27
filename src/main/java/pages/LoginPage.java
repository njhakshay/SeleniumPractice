package pages;

import config.ConfigLoader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.time.Duration;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    By username = By.id("user-name");
    By password = By.id("password");
    By loginBtn = By.id("login-button");
    @FindBy(xpath="//div[text()='Sauce Labs Onesie']")
    WebElement product;

    public void open(){
        driver.get(ConfigLoader.getProperty("baseUri"));
    }

    public void login(String user, String pass) {
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginBtn).click();
    }

    public String pageTitle(){
        return driver.getTitle();
    }

    public boolean productDisplayed(){
        return new WebDriverWait(driver,Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOf(product)).isDisplayed();
    }
}
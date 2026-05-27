package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import utils.WaitUtil;

public class AmazonPage {
    private WebDriver driver;
    private String webUrl;
    private By freshPanel = By.id("nav-link-groceries");
    private By freshMeat = By.xpath("//img[@alt='Amazon Fresh Meat']");

    public AmazonPage(WebDriver driver){
       this.driver = driver;
    }

    public void openAmazonPage(){
        //driver.get("https://www.amazon.in/");
        driver.get("https://www.onlinegdb.com/online_java_compiler");
    }

    public void clickOnFreshMeat(){
        Actions act = new Actions(driver);
        act.moveToElement(WaitUtil.waitForVisibility(this.driver,freshPanel)).perform();
        WaitUtil.waitForVisibility(this.driver,freshMeat).click();
    }
}

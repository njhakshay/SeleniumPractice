package stepdefinitions;

import base.Base;
import config.ConfigLoader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import pages.LoginPage;
import pages.ProductPage;

import java.util.Set;

public class DropDownSteps {
    ProductPage prod = new ProductPage(Base.getDriver());
    LoginPage loginpage = new LoginPage(Base.getDriver());
    private WebElement drop ;
    @Given("user logged into page")
    public void userLog(){
        loginpage.open();
        loginpage.login(ConfigLoader.getProperty("username"),ConfigLoader.getProperty("password"));
    }

    @When("user clicked on dropdown")
    public void clickOnDropDown(){
        drop = prod.getDropDownElements();
    }

    @When("user click on new tab")
    public void openNewTab(){
        JavascriptExecutor js = (JavascriptExecutor) Base.getDriver();
        js.executeScript("window.open()");
    }
    @Then("all options should be displayed and sort price low to high")
    public void elementDisplayedDropdown(){
        prod.selectDropdown("Price (low to high)");
        String text = prod.selectedText();
        Assert.assertEquals(text,"Price (low to high)");
        prod.selectDropdown("Name (Z to A)");
        String text1 = prod.selectedText();
        Assert.assertEquals(text1,"Name (Z to A)");
    }

    @Then("he is able to switch to new tab")
    public void switchTab(){
        Set<String> windows = Base.getDriver().getWindowHandles();
        for(String s:windows){
            if(s.equals(Base.getDriver().getWindowHandle()))Base.getDriver().switchTo().window(s);
        }
        JavascriptExecutor js = (JavascriptExecutor) Base.getDriver();
        js.executeScript("window.scrollBy(0,500)");
        System.out.println("reached");
    }
}

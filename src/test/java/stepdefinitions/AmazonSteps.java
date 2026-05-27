package stepdefinitions;

import base.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import pages.AmazonPage;

public class AmazonSteps {
    AmazonPage apage = new AmazonPage(Base.getDriver());
    WebDriver driver = Base.getDriver();
    @Given("user open amazon page")
    @Given("user open code page")
    public void amazonPage(){
        apage.openAmazonPage();
    }

    @Then("open freshmeat section")
    public void openFreshMeatSection(){
        apage.clickOnFreshMeat();
    }
    @When("open paste code")
    public void openPasteCode(){
        JavascriptExecutor js = (JavascriptExecutor) driver;

        String code = "public class Main {\n" +
                "    public static void main(String[] args) {\n" +
                "        int a=10;\n" +
                "    }\n" +
                "}";

        js.executeScript(
                "ace.edit('editor_1').setValue(arguments[0], -1);",
                code
        );
    }

    @Then("popup should appear")
    public void popUpappears() throws InterruptedException {
        Thread.sleep(3000);
        driver.close();
    }
}

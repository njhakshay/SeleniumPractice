package stepdefinitions;

import base.Base;
import config.ConfigLoader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import pages.LoginPage;
import utils.ScreenshotUtil;

public class LoginTestSteps {
    LoginPage loginpage = new LoginPage(Base.getDriver());
    SoftAssert soft = new SoftAssert();
    @Given("user is on login page")
    public void userLoginPage(){
        loginpage.open();
    }

    @When("user enters username and password")
    public void userEntersUserNamePassword(){
        loginpage.login(ConfigLoader.getProperty("username"),ConfigLoader.getProperty("password"));
    }

    @Then("user should see dashboard")
    public void userShouldSeeDashboard(){
        System.out.print("user see dashboard");
        soft.assertEquals(loginpage.pageTitle(),"Swag");
        soft.assertTrue(loginpage.productDisplayed());
        soft.assertAll();
    }

}

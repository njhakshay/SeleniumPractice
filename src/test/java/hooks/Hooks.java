package hooks;

import base.Base;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.checkerframework.checker.units.qual.C;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Hooks {

    @Before
    public void setup() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        Base.initializeDriver();
        //Base.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @After
    public void teardown(Scenario scenario) throws InterruptedException {
        if (scenario.isFailed()) {

            byte[] screenshot = ((TakesScreenshot) Base.getDriver())
                    .getScreenshotAs(OutputType.BYTES);

            scenario.attach(screenshot, "image/png", "Failure Screenshot");

        }
        Base.getDriver().quit();
    }
}
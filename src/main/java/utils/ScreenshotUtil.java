package utils;

import base.Base;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class ScreenshotUtil {

    public static byte[] takeScreenshot() {
        return ((TakesScreenshot) Base.getDriver())
                .getScreenshotAs(OutputType.BYTES);
    }
}
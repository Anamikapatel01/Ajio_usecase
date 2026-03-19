package utils;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.*;
import org.apache.commons.io.FileUtils;

public class Screenshotutils {

    public static String captureScreenshot(WebDriver driver, String testName) {

        String path = System.getProperty("user.dir") + "/screenshots/" + testName + ".png";

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        try {
            FileUtils.copyFile(src, new File(path));
        } catch (IOException e) {
            e.printStackTrace();
        }

        return path;
    }
}
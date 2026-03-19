package utils;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.*;
import org.apache.commons.io.FileUtils;

public class Screenshotutils {

    public static String captureScreenshot(WebDriver driver, String testName) {

        // Unique file name
        String fileName = testName + "_" + System.currentTimeMillis() + ".png";

        // Folder path (root/screenshots)
        String folderPath = System.getProperty("user.dir") + "/screenshots/";

        // Full path
        String fullPath = folderPath + fileName;

        // Create folder if not exists
        File folder = new File(folderPath);
        if (!folder.exists()) {
            folder.mkdir();
        }

        // Capture screenshot
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        try {
            FileUtils.copyFile(src, new File(fullPath));
        } catch (IOException e) {
            e.printStackTrace();
        }

        return fullPath;
    }
}
package util;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;

public class screenShotUtils {
    public static String takeScreenShot(WebDriver driver ,String name)
    {
        try {
            File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destFile = new File("test-output/screenshots/" + name + ".png");
            FileUtils.copyFile(scrFile, destFile);
            allureUtils.attachScreenshotToAllure(destFile.getPath(), name);
        }
        catch (Exception e)
        {
            System.out.println("Failed to take screenshot: " + e.getMessage());
        }
        return null;
    }
}

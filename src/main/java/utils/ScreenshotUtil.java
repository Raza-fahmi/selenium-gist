package utils;

import drivers.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class ScreenshotUtil {

    private ScreenshotUtil() {
    }

    public static String capture(String testName) {

        try {

            File source =
                    ((TakesScreenshot)
                            DriverFactory.getDriver())
                            .getScreenshotAs(OutputType.FILE);

            String destination =
                    System.getProperty("user.dir")
                            + "/screenshots/"
                            + testName
                            + ".png";

            Files.copy(
                    source.toPath(),
                    new File(destination).toPath(),
                    StandardCopyOption.REPLACE_EXISTING
            );

            return destination;

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to capture screenshot",
                    e
            );
        }
    }
}
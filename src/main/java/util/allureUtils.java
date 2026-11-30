package util;

import com.google.common.collect.ImmutableMap;
import io.qameta.allure.Allure;
import org.apache.commons.io.FileUtils;
import java.io.File;
import java.nio.file.Path;

import static com.github.automatedowl.tools.AllureEnvironmentWriter.allureEnvironmentWriter;
import static java.nio.file.Files.newInputStream;

public class allureUtils {
    //clean allure result folder before each test run
    public static void cleanAllureReport(){
        FileUtils.deleteQuietly(new File("test-output/allure-results"));
    }

    //attachment
    public static void attachScreenshotToAllure(String screenPath, String screenName) {

        try {
            Allure.addAttachment(screenName, newInputStream(Path.of(screenPath)));
        } catch (Exception e) {
            System.out.println("Failed to attach screenshot to Allure report: " + e.getMessage());
        }
    }

    //Env
    public static void setAllureEnvironment() {
        allureEnvironmentWriter(
                ImmutableMap.<String, String>builder()
                        .put("OS", ReadProrerties.getProperty("os.name"))
                        .put("JDK Version", ReadProrerties.getProperty("java.runtime.version"))
                        .put("URL", "https://www.amazon.eg/")
                        .build(),
                ReadProrerties.getProperty("user.dir")
                        + File.separator + "test-output/allure-results" + File.separator
        );
    }
}

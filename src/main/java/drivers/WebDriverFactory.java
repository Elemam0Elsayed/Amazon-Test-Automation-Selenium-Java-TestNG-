
package drivers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ThreadGuard;
import util.ReadProrerties;

public class WebDriverFactory {

    private static final String browser =
            ReadProrerties.getProperty("browserType");

    private static final ThreadLocal<WebDriver> driverThreadLocal =
            new ThreadLocal<>();

    private static WebDriver getDriver() {

        Browser browserType =
                Browser.valueOf(browser.toUpperCase());

        AbstractDriver abstractDriver =
                browserType.getDriverFactory();

        return abstractDriver.createDriver();
    }

    public static WebDriver initDriver() {

        WebDriver driver =
                ThreadGuard.protect(getDriver());

        driverThreadLocal.set(driver);

        return driverThreadLocal.get();
    }

    public static WebDriver getInstance() {
        return driverThreadLocal.get();
    }

    public static void quitDriver() {

        if (driverThreadLocal.get() != null) {

            driverThreadLocal.get().quit();

            driverThreadLocal.remove();
        }
    }
}

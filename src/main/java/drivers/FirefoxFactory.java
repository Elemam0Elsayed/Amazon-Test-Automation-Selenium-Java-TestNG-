
package drivers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class FirefoxFactory extends AbstractDriver {

    @Override
    public WebDriver createDriver() {

        FirefoxOptions options = new FirefoxOptions();

        if (Boolean.getBoolean("headless")) {
            options.addArguments("--headless=new", "--window-size=1920,1080");
        }

        return new FirefoxDriver(options);
    }
}

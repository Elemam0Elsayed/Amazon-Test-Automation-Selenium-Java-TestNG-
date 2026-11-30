
package drivers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class FirefoxFactory extends AbstractDriver {

    @Override
    public WebDriver createDriver() {

        FirefoxOptions options = new FirefoxOptions();

        return new FirefoxDriver(options);
    }
}

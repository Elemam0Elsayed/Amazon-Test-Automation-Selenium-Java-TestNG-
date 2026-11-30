
package drivers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.safari.SafariOptions;

public class SafariFactory extends AbstractDriver {

    @Override
    public WebDriver createDriver() {

        SafariOptions options = new SafariOptions();

        return new SafariDriver(options);
    }
}

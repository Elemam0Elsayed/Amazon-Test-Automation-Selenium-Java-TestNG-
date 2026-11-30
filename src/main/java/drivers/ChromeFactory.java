
package drivers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ChromeFactory extends AbstractDriver {

    @Override
    public WebDriver createDriver() {

        ChromeOptions options = new ChromeOptions();

        return new ChromeDriver(options);
    }
}

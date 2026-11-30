
package drivers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class EdgeFactory extends AbstractDriver {

    @Override
    public WebDriver createDriver() {

        EdgeOptions options = new EdgeOptions();

        return new EdgeDriver(options);
    }
}

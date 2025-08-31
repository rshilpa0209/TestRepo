package base;

import org.openqa.selenium.WebDriver;
import utils.DriverFactory;

public class BaseTest {

    protected WebDriver driver;

    public BaseTest() {
        this.driver = DriverFactory.getDriver();
    }
}

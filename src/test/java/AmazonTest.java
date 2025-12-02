import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;

public class AmazonTest {

    public WebDriver driver;

    @Parameters("browser")
    @BeforeMethod
    public void setup(String browser) throws MalformedURLException {
        DesiredCapabilities dc = new DesiredCapabilities();
        if (browser.equalsIgnoreCase("chrome")) {
            dc.setBrowserName("chrome");
        } else if (browser.equalsIgnoreCase("firefox")) {
            dc.setBrowserName("firefox");
        } else if (browser.equalsIgnoreCase("edge")) {
            dc.setBrowserName("MicrosoftEdge");
        }
        driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), dc);
        driver.manage().window().maximize();
    }

    @Test
    public void amazonSearchTest() {
        driver.get("https://www.amazon.com");
        // Add your Amazon search test logic here
        System.out.println("Title: " + driver.getTitle());
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
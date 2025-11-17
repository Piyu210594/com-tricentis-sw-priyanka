package browserfactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class BaseTest {

    // WebDriver instance shared across all tests
    public static WebDriver driver;

    // Default browser name (can be changed as needed)
    public String browser = "Chrome";

    /**
     * Method to open the browser and launch the given URL.
     *
     * @param baseURL The URL of the application to be tested
     */
    public void openBrowser(String baseURL) {

        // Conditional block to choose the browser based on the 'browser' variable
        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else {
            System.out.println("Wrong browser name");
            return; // Stop execution if the browser name is invalid
        }

        // Launch the given URL
        driver.get(baseURL);

        // Maximize the browser window
        driver.manage().window().maximize();

        // Apply implicit wait for element loading
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }

    /**
     * Method to close the browser after test execution
     */
    public void closeBrowser() {
        // Quit the driver session and close the browser
        driver.quit();
    }

}

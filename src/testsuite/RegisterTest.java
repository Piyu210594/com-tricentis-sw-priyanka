package testsuite;

import browserfactory.BaseTest;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;

public class RegisterTest extends BaseTest {

    // Base URL for the Demo Web Shop application
    String baseUrl = "https://demowebshop.tricentis.com/";

    /**
     * This method runs before each test and opens the browser with the base URL.
     */
    @Before
    public void setUp() {
        openBrowser(baseUrl);
    }

    /**
     * Test Case: Verify user can navigate to the Register page successfully.
     */
    @Test
    public void userShouldNavigateToRegisterPageSuccessfully() {

        // Expected heading text on the Register page
        String expectedText = "Register";

        // Click on the "Register" link from the homepage
        driver.findElement(By.linkText("Register")).click();

        // Capture the header text on the page
        String actualText = driver.findElement(By.xpath("//h1")).getText();

        // Print for debugging purposes
        System.out.println(actualText);

        // Validate that the user is on the Register page
        Assert.assertEquals("Not navigated to the Register page", expectedText, actualText);
    }

    /**
     * Test Case: Verify user can register a new account successfully.
     */
    @Test
    public void userShouldRegisterAccountSuccessfully() {

        // Navigate to Register page
        driver.findElement(By.linkText("Register")).click();

        // Gender selection logic
        String radio = "Female";  // Change to "Male" if required

        if (radio.equalsIgnoreCase("male")) {
            driver.findElement(By.id("gender-male")).click();
        } else if (radio.equalsIgnoreCase("female")) {
            driver.findElement(By.id("gender-female")).click();
        } else {
            System.out.println("Please select Gender: male or female");
        }

        // Fill out registration form fields
        driver.findElement(By.id("FirstName")).sendKeys("Priyanka");
        driver.findElement(By.id("LastName")).sendKeys("Mahida");
        driver.findElement(By.id("Email")).sendKeys("piyu235@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("piyu123");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("piyu123");

        // Click on the Register button
        driver.findElement(By.id("register-button")).click();

        // Expected confirmation message after successful registration
        String expectedText = "Your registration completed";

        // Get actual message displayed
        String actualText = driver.findElement(By.xpath("//div[@class='result']")).getText();

        // Print for debugging
        System.out.println(actualText);

        // Validate registration success message
        Assert.assertEquals("User is not Registered", expectedText, actualText);
    }

    /**
     * This method runs after every test and closes the browser
     */
    @After
    public void tearDown() {
        closeBrowser();
    }
}

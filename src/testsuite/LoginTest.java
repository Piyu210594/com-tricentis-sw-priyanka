package testsuite;

import browserfactory.BaseTest;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LoginTest extends BaseTest {

    // Base URL of the application under test
    String baseUrl = "https://demowebshop.tricentis.com/";

    /**
     * This method runs before every test and opens the browser
     */
    @Before
    public void setUp() {
        openBrowser(baseUrl);
    }

    /**
     * Test case: Verify user can navigate to login page successfully
     */
    @Test
    public void userShouldNavigateToLoginPageSuccessfully() {

        // Print the page title for debugging purposes
        System.out.println(driver.getTitle());

        // Expected text on login page
        String expectedText = "Welcome, Please Sign In!";

        // Click on 'Log in' link
        driver.findElement(By.linkText("Log in")).click();

        // Get the heading text from the login page
        String actualText = driver.findElement(By.xpath("//h1")).getText();

        // Print actual text for debugging
        System.out.println(actualText);

        // Assert that user is redirected to the login page
        Assert.assertEquals("Not redirect to login page", expectedText, actualText);
    }

    /**
     * Test case: Verify user can log in successfully with valid credentials
     */
    @Test
    public void userShouldLoginSuccessfullyWithValidCredentials() {

        // Navigate to login page
        driver.findElement(By.linkText("Log in")).click();

        // Enter valid email
        driver.findElement(By.id("Email")).sendKeys("abc123z@xyz.com");

        // Enter valid password
        driver.findElement(By.id("Password")).sendKeys("Piyu123");

        // Expected text on Home page after login
        String expectedText = "Welcome to our store";

        // Click login button
        driver.findElement(By.xpath("//input[@value='Log in']")).click();

        // Locate the welcome text element
        WebElement element = driver.findElement(By.xpath("//div[1]/h2"));

        // Get the actual text displayed
        String actualText = element.getText();

        // Assert welcome message is displayed correctly
        Assert.assertEquals("Given text is not displayed as expected", expectedText, actualText);
    }

    /**
     * Test case: Verify login error message with invalid credentials
     */
    @Test
    public void verifyTheErrorMessage() {

        // Navigate to login page
        driver.findElement(By.linkText("Log in")).click();

        // Enter invalid email
        driver.findElement(By.id("Email")).sendKeys("abc123z3@xyz.com");

        // Enter invalid password
        driver.findElement(By.id("Password")).sendKeys("Piyu1235");

        // Expected error message displayed after failed login
        String expectedText =
                "Login was unsuccessful. Please correct the errors and try again.\n" +
                        "No customer account found";

        // Click login button
        driver.findElement(By.xpath("//input[@value='Log in']")).click();

        // Capture the actual error text
        String actualText =
                driver.findElement(By.xpath("//div[@class='validation-summary-errors']")).getText();

        // Verify error message is correct
        Assert.assertEquals("Invalid error message displayed", expectedText, actualText);
    }

    /**
     * This method runs after every test and closes the browser
     */
    @After
    public void tearDown() {
        closeBrowser();
    }
}

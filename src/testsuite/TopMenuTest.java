package testsuite;

import browserfactory.BaseTest;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;

public class TopMenuTest extends BaseTest {

    // Base URL for Demo Web Shop
    String baseUrl = "https://demowebshop.tricentis.com/";

    /**
     * Runs before each test – opens the browser and loads the base URL
     */
    @Before
    public void setUp() {
        // Open browser and navigate to the base URL
        openBrowser(baseUrl);
    }

    /**
     * Test Case: Verify navigation to Computers page
     */
    @Test
    public void userShouldNavigateToComputerPageSuccessfully() {
        String expectedText = "Computers"; // Expected header text

        // Click on Computers tab in the top menu
        driver.findElement(By.linkText("Computers")).click();

        // Get the header text of the page after navigation
        String actualText = driver.findElement(By.xpath("//h1")).getText();
        System.out.println(actualText); // Print actual text for debugging

        // Verify that the actual header matches the expected header
        Assert.assertEquals("Not navigated to the Computers page", expectedText, actualText);
    }

    /**
     * Test Case: Verify navigation to Electronics page
     */
    @Test
    public void userShouldNavigateToElectronicsPageSuccessfully() {
        String expectedText = "Electronics"; // Expected header text

        // Click on Electronics tab in the top menu
        driver.findElement(By.linkText("Electronics")).click();

        // Get the header text of the page after navigation
        String actualText = driver.findElement(By.xpath("//h1")).getText();
        System.out.println(actualText); // Print actual text for debugging

        // Verify that the actual header matches the expected header
        Assert.assertEquals("Not navigated to the Electronics page", expectedText, actualText);
    }

    /**
     * Test Case: Verify navigation to Apparel & Shoes page
     */
    @Test
    public void userShouldNavigateToApparelAndShoesPageSuccessfully() {
        String expectedText = "Apparel & Shoes"; // Expected header text

        // Click on Apparel & Shoes tab in the top menu
        driver.findElement(By.linkText("Apparel & Shoes")).click();

        // Get the header text of the page after navigation
        String actualText = driver.findElement(By.xpath("//h1")).getText();
        System.out.println(actualText); // Print actual text for debugging

        // Verify that the actual header matches the expected header
        Assert.assertEquals("Not navigated to the Apparel & Shoes page", expectedText, actualText);
    }

    /**
     * Test Case: Verify navigation to Digital Downloads page
     */
    @Test
    public void userShouldNavigateToDigitalDownloadsPageSuccessfully() {
        String expectedText = "Digital downloads"; // Expected header text

        // Click on Digital Downloads tab in the top menu
        driver.findElement(By.linkText("Digital downloads")).click();

        // Get the header text of the page after navigation
        String actualText = driver.findElement(By.xpath("//h1")).getText();
        System.out.println(actualText); // Print actual text for debugging

        // Verify that the actual header matches the expected header
        Assert.assertEquals("Not navigated to the Digital downloads page", expectedText, actualText);
    }

    /**
     * Test Case: Verify navigation to Books page
     */
    @Test
    public void userShouldNavigateToBooksPageSuccessfully() {
        String expectedText = "Books"; // Expected header text

        // Click on Books tab in the top menu
        driver.findElement(By.linkText("Books")).click();

        // Get the header text of the page after navigation
        String actualText = driver.findElement(By.xpath("//h1")).getText();
        System.out.println(actualText); // Print actual text for debugging

        // Verify that the actual header matches the expected header
        Assert.assertEquals("Not navigated to the Books page", expectedText, actualText);
    }

    /**
     * Test Case: Verify navigation to Jewelry page
     */
    @Test
    public void userShouldNavigateToJewelryPageSuccessfully() {
        String expectedText = "Jewelry"; // Expected header text

        // Click on Jewelry tab in the top menu
        driver.findElement(By.linkText("Jewelry")).click();

        // Get the header text of the page after navigation
        String actualText = driver.findElement(By.xpath("//h1")).getText();
        System.out.println(actualText); // Print actual text for debugging

        // Verify that the actual header matches the expected header
        Assert.assertEquals("Not navigated to the Jewelry page", expectedText, actualText);
    }

    /**
     * Test Case: Verify navigation to Gift Cards page
     */
    @Test
    public void userShouldNavigateToGiftCardsPageSuccessfully() {
        String expectedText = "Gift Cards"; // Expected header text

        // Click on Gift Cards tab in the top menu
        driver.findElement(By.linkText("Gift Cards")).click();

        // Get the header text of the page after navigation
        String actualText = driver.findElement(By.xpath("//h1")).getText();
        System.out.println(actualText); // Print actual text for debugging

        // Verify that the actual header matches the expected header
        Assert.assertEquals("Not navigated to the Gift Cards page", expectedText, actualText);
    }

    /**
     * Runs after each test – closes the browser
     */
    @After
    public void tearDown() {
        closeBrowser(); // Close browser after each test to avoid session conflicts
    }
}

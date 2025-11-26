package desktops;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import utilities.Utility;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DesktopsTest extends Utility {

    String baseUrl = "http://tutorialsninja.com/demo/index.php?";

    @Before
    public void setUp() {
        openBrowser(baseUrl);
    }

    @Test
    public void verifyProductArrangeInAlphaBaticalOrder() throws InterruptedException {

        // Hover and click Desktops
        mouseHoverToElementAndClick(By.linkText("Desktops"));
        clickOnElement(By.linkText("Show All Desktops"));  // FIXED

        // Sort Z-A
        selectByVisibleTextFromDropDown(By.id("input-sort"), "Name (Z - A)");

        Thread.sleep(1000); // Small wait to load sorted list

        // Fetch product names
        List<String> productNames = new ArrayList<>();
        driver.findElements(By.cssSelector(".product-thumb h4 a"))
                .forEach(e -> productNames.add(e.getText().trim()));

        // Reverse sorted list
        List<String> sorted = new ArrayList<>(productNames);
        Collections.sort(sorted, Collections.reverseOrder());

        Assert.assertEquals(sorted, productNames);
    }

    @Test
    public void verifyProductAddedToShoppingCartSuccessFully() throws InterruptedException {

        // Change currency to £ Pound Sterling
        clickOnElement(By.xpath("//span[text()='Currency']"));
        clickOnElement(By.xpath("//button[contains(text(),'£ Pound Sterling')]"));

        // Go to Desktops
        mouseHoverToElementAndClick(By.linkText("Desktops"));
        clickOnElement(By.linkText("Show All Desktops"));  // FIXED TEXT

        // Sort A-Z
        selectByVisibleTextFromDropDown(By.id("input-sort"), "Name (A - Z)");

        // Click HP LP3065
        clickOnElement(By.linkText("HP LP3065"));

        // Verify correct product page
        Assert.assertEquals("HP LP3065", getTextFromElement(By.xpath("//h1")));

        // Select date (field needs clear)
        clearText(By.id("input-option225"));
        sendTextToElement(By.id("input-option225"), "2024-11-27");

        // Quantity
        clearText(By.id("input-quantity"));
        sendTextToElement(By.id("input-quantity"), "1");

        // Add to cart
        clickOnElement(By.id("button-cart"));

        Thread.sleep(1000);

        // Verify success message
        Assert.assertTrue(
                getTextFromElement(By.cssSelector(".alert-success"))
                        .contains("Success: You have added HP LP3065")
        );

        // Click shopping cart from success message
        clickOnElement(By.xpath("//a[contains(text(),'shopping cart')]"));

        // Verify Shopping Cart page
        Assert.assertEquals("Shopping Cart", getTextFromElement(By.xpath("//h1")));

        // Verify product name
        Assert.assertEquals("HP LP3065", getTextFromElement(By.linkText("HP LP3065")));

        // Verify date
        Assert.assertTrue(
                getTextFromElement(By.xpath("//small[contains(text(),'2024-11-27')]"))
                        .contains("2024-11-27")
        );

        // Verify model
        Assert.assertEquals("Product 21", getTextFromElement(By.xpath("//td[text()='Product 21']")));

        // Verify price (unit price)
        Assert.assertEquals("£74.73", getTextFromElement(By.xpath("(//td[contains(text(),'£')])[3]")));
    }

    @After
    public void tearDown() {
        closeBrowser();
    }
}
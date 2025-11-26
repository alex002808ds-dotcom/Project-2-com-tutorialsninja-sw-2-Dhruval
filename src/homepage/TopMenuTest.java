
package homepage;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import utilities.Utility;

public class TopMenuTest extends Utility {

    String baseUrl = "http://tutorialsninja.com/demo/index.php?";

    @Before
    public void setUp() {
        openBrowser(baseUrl);
    }

    public void selectMenu(String menu) {
        clickOnElement(By.linkText(menu));
    }

    @Test
    public void verifyUserShouldNavigateToDesktopsPageSuccessfully() {
        mouseHoverToElementAndClick(By.linkText("Desktops"));
        selectMenu("Show AllDesktops");
        Assert.assertEquals(getTextFromElement(By.xpath("//h2[contains(text(),'Desktops')]")), "Desktops");
    }

    @Test
    public void verifyUserShouldNavigateToLaptopsAndNotebooksPageSuccessfully() {
        mouseHoverToElementAndClick(By.linkText("Laptops & Notebooks"));
        selectMenu("Show AllLaptops & Notebooks");
        Assert.assertEquals(getTextFromElement(By.xpath("//h2[contains(text(),'Laptops & Notebooks')]")), "Laptops & Notebooks");
    }

    @Test
    public void verifyUserShouldNavigateToComponentsPageSuccessfully() {
        mouseHoverToElementAndClick(By.linkText("Components"));
        selectMenu("Show AllComponents");
        Assert.assertEquals(getTextFromElement(By.xpath("//h2[contains(text(),'Components')]")), "Components");
    }

    @After
    public void tearDown() {
        closeBrowser();
    }
}
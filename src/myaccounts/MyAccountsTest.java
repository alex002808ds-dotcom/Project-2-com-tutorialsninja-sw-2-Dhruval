package myaccounts;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utilities.Utility;

import java.util.List;

public class MyAccountsTest extends Utility {

    String baseUrl = "http://tutorialsninja.com/demo/index.php?";

    @Before
    public void setUp() {
        openBrowser(baseUrl);
    }

    public void selectMyAccountOptions(String option) {
        clickOnElement(By.xpath("//span[text()='My Account']"));
        List<WebElement> options = driver.findElements(By.xpath("//a[contains(@href,'route=account')]"));

        for (WebElement e : options) {
            if (e.getText().equals(option)) {
                e.click();
                break;
            }
        }
    }

    @Test
    public void verifyUserShouldNavigateToRegisterPageSuccessfully() {
        clickOnElement(By.xpath("//span[text()='My Account']"));
        selectMyAccountOptions("Register");
        Assert.assertEquals(getTextFromElement(By.xpath("//h1")), "Register Account");
    }

    @Test
    public void verifyUserShouldNavigateToLoginPageSuccessfully() {
        clickOnElement(By.xpath("//span[text()='My Account']"));
        selectMyAccountOptions("Login");
        Assert.assertEquals(getTextFromElement(By.xpath("//h2[contains(text(),'Returning Customer')]")), "Returning Customer");
    }

    @Test
    public void verifyThatUserRegisterAccountSuccessfully() {

        clickOnElement(By.xpath("//span[text()='My Account']"));
        selectMyAccountOptions("Register");

        sendTextToElement(By.id("input-firstname"), "John");
        sendTextToElement(By.id("input-lastname"), "Smith");
        sendTextToElement(By.id("input-email"), "test" + System.currentTimeMillis() + "@gmail.com");
        sendTextToElement(By.id("input-telephone"), "0123456789");
        sendTextToElement(By.id("input-password"), "123456");
        sendTextToElement(By.id("input-confirm"), "123456");

        clickOnElement(By.xpath("//input[@name='newsletter' and @value='1']"));
        clickOnElement(By.name("agree"));
        clickOnElement(By.cssSelector("input.btn-primary"));

        Assert.assertEquals(getTextFromElement(By.xpath("//h1")), "Your Account Has Been Created!");

        clickOnElement(By.linkText("Continue"));
        clickOnElement(By.xpath("//span[text()='My Account']"));
        selectMyAccountOptions("Logout");

        Assert.assertEquals(getTextFromElement(By.xpath("//h1")), "Account Logout");

        clickOnElement(By.linkText("Continue"));
    }

    @Test
    public void verifyThatUserShouldLoginAndLogoutSuccessfully() {
        clickOnElement(By.xpath("//span[text()='My Account']"));
        selectMyAccountOptions("Login");

        sendTextToElement(By.id("input-email"), "your email here");
        sendTextToElement(By.id("input-password"), "password here");

        clickOnElement(By.cssSelector("input.btn-primary"));

        Assert.assertEquals(getTextFromElement(By.xpath("//h2[contains(text(),'My Account')]")), "My Account");

        clickOnElement(By.xpath("//span[text()='My Account']"));
        selectMyAccountOptions("Logout");

        Assert.assertEquals(getTextFromElement(By.xpath("//h1")), "Account Logout");

        clickOnElement(By.linkText("Continue"));
    }

    @After
    public void tearDown() {
        closeBrowser();
    }
}
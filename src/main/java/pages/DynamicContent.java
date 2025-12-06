package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.apache.commons.io.FileUtils;

public class DynamicContent {

    private WebDriver driver;
    private WebDriverWait wait;

    private By contactLink = By.cssSelector("a[href='/customer-service/contact']");
    private By dynamicTitle = By.cssSelector("h1 span strong"); // כותרת הדף משתנה ל"הצור קשר" לאחר לחיצה

    public DynamicContent(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void takeScreenshot(String fileName) {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        try {
            FileUtils.copyFile(src, new File("./screenshots/" + fileName + ".png"));
        } catch (IOException e) {
            System.out.println("Error saving screenshot: " + e.getMessage());
        }
    }

    public void clickContact() {
        driver.findElement(contactLink).click();
    }

    public void waitForDynamicChange() {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(dynamicTitle, "צור קשר"));
    }
}

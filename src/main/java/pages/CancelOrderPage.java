package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class CancelOrderPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By firstNameField = By.cssSelector("#cancel\\.firstname");
    private By lastNameField = By.cssSelector("#cancel\\.lastname");
    private By phoneField = By.cssSelector("#cancel\\.tel");
    private By emailField = By.cssSelector("#cancel\\.email");
    private By reasonSelect = By.cssSelector("#cancel\\.subject");
    private By messageField = By.cssSelector("#cancel\\.content");
    private By submitButton = By.cssSelector("button[title=\"שלח\"]");

    // הודעת הצלחה
    private By successMessage = By.cssSelector(".success-message");

    // הודעות שגיאה כלליות (יש להתאים אם משתנה באתר)
    private By errorMessages = By.cssSelector(".mage-error, .field-error, .validation-failed");

    public CancelOrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // מילוי השדות
    public void enterFirstName(String value) { driver.findElement(firstNameField).sendKeys(value); }
    public void enterLastName(String value) { driver.findElement(lastNameField).sendKeys(value); }
    public void enterPhone(String value) { driver.findElement(phoneField).sendKeys(value); }
    public void enterEmail(String value) { driver.findElement(emailField).sendKeys(value); }
    public void enterMessage(String value) { driver.findElement(messageField).sendKeys(value); }

    public void selectReason(String reason) {
        new Select(driver.findElement(reasonSelect)).selectByVisibleText(reason);
    }

    public void clickSubmit() {
        driver.findElement(submitButton).click();
    }

    public String getSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage)).getText();
    }

    // ניקוי שדה
    public void clearAllFields() {
        driver.findElement(firstNameField).clear();
        driver.findElement(lastNameField).clear();
        driver.findElement(phoneField).clear();
        driver.findElement(emailField).clear();
        driver.findElement(messageField).clear();
    }

    // קבלת שגיאות
    public boolean hasErrors() {
        return driver.findElements(errorMessages).size() > 0;
    }

    public int getErrorCount() {
        return driver.findElements(errorMessages).size();
    }
}

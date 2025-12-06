package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private By quantityProduct = By.cssSelector(".product-item-quantity .control a.step-up");
    private By sizeProduct= By.cssSelector(".swatch-select.size");
    private By addToCartButton = By.cssSelector("#product-addtocart-button");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));

    }
    private WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }


    public void setQuantity(int quantity) {
        for (int i = 1; i < quantity; i++) {
            driver.findElement(quantityProduct).click();
        }
    }
    public void setSizeProduct(String size) {
        Select select = new Select(waitForVisibility(sizeProduct));
        select.selectByVisibleText(size);
    }

    public CartPage addToCart() {
        driver.findElement(addToCartButton).click();
        return new CartPage(driver);
    }
}

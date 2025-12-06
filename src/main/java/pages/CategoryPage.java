package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CategoryPage {
    private WebDriver driver;
    private By firstProduct = By.cssSelector("ul.products.list.items.product-items > li:first-child");

    public CategoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public ProductPage openFirstProduct() {
        WebElement product = driver.findElement(firstProduct);
        product.click();
        return new ProductPage(driver);
    }
}

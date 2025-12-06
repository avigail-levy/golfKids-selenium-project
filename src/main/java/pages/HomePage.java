package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By popupCloseButton = By.cssSelector("a .icon-cross");
    private By childrenCategory = By.cssSelector("div[aria-label=\"MENU\"] .nav-list li.menu_item_layout_cols_banner > a.nav_link[title=\"ילדים\"]");
    private By babyCategory = By.cssSelector("div[aria-label=\"MENU\"] .nav-list li.menu_item_layout_cols_banner > a.nav_link[title=\"תינוקות\"]");
    private By onlineOnlyCategory = By.cssSelector(".nav-list > li:nth-child(4) > a[title=\"בלעדי באתר\"]");
    private By cartButton = By.cssSelector(".mini-wrapper.mini-cart.minicart-wrapper.minicart-popup");
    private By cancelOrder = By.cssSelector("a[href*=\"cancel-order\"]");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        // יצירת WebDriverWait מרכזי לשימוש בכל המתנה
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void openHomePage() {
        driver.get("https://www.golfkids.co.il/");
    }
    // פונקציה עזר ללחיצה עם המתנה
    private void clickWhenClickable(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.click();
    }

    // סוגר את הפופאפ אם קיים
    public void closePopup() {
        try {
            clickWhenClickable(popupCloseButton);
        } catch (Exception e) {
            // אם הפופאפ לא מופיע, ממשיכים בלי בעיה
        }
    }
//    public void openMenu() {
//        clickWhenClickable(menu);
//        new CategoryPage(driver);
//    }

    public CategoryPage openChildrenCategory() {
        clickWhenClickable(childrenCategory);
        return new CategoryPage(driver);
    }

    public CategoryPage openBabyCategory() {
        clickWhenClickable(babyCategory);
        return new CategoryPage(driver);
    }

    public CategoryPage openonlineOnlyCategory() {
        clickWhenClickable(onlineOnlyCategory);
        return new CategoryPage(driver);
    }
    public void openCart() {
        clickWhenClickable(cartButton);
    }
    public CancelOrderPage openCancelOrderPage() {
        clickWhenClickable(cancelOrder);
        return new CancelOrderPage(driver);
    }




}

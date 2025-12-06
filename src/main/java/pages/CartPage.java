package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CartPage {
    private WebDriver driver;

    // Locator לרשימת המוצרים בעגלה
    private By productRows = By.cssSelector(".text div .counter");

    private By cartItems = By.cssSelector(".minicart-items li");

    // Locator למחיר הכולל בעגלה
    private By totalPrice = By.cssSelector("#cart-totals > div.grand_total-total.grand_total-sum-60 > div.amount > span");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * שליפת כל הפריטים בעגלה עם שם ומחיר
     * @return רשימה של Map עם name ו-price לכל פריט
     */
//    public List<Map<String, String>> getCartItems() {
//        List<Map<String, String>> itemsList = new ArrayList<>();
//        List<WebElement> rows = driver.findElements(cartItems);
//
//        for (int i = 0; i < rows.size(); i++) {
//            // בונים את ה-locator דינמית לכל פריט לפי nth-child
//            By nameLocator = By.cssSelector(String.format(".minicart-items li:nth-child(%d) h2.product-mini_cart-name", i + 1));
//            By priceLocator = By.cssSelector(String.format(".minicart-items li:nth-child(%d) .product-item-price span[aria-label]", i + 1));
//
//            String name = driver.findElement(nameLocator).getText();
//            String price = driver.findElement(priceLocator).getText();
//
//            Map<String, String> item = new HashMap<>();
//            item.put("name", name);
//            item.put("price", price);
//
//            itemsList.add(item);
//        }

//        return itemsList;

public List<Map<String, String>> getCartItems() {
    List<Map<String, String>> itemsList = new ArrayList<>();
    List<WebElement> rows = driver.findElements(cartItems);

    for (WebElement row : rows) {
        String name = row.findElement(By.cssSelector("h2.product-mini_cart-name")).getText();
        String price = row.findElement(By.cssSelector(".product-item-price span[aria-label]")).getText();

        Map<String, String> item = new HashMap<>();
        item.put("name", name);
        item.put("price", price);

        itemsList.add(item);
    }

    return itemsList;
}


/**
     * שליפת המחיר הכולל של העגלה
     * @return מחרוזת של מחיר כולל
     */
    public String getTotalPrice() {
        return driver.findElement(totalPrice).getText();
    }
}
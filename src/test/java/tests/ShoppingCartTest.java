package tests;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import org.openqa.selenium.WebDriver;
import pages.*;
import utils.DriverManager;
import utils.ExcelWriter;
//import utils.ExcelWriter;

import java.time.Duration;
import java.util.List;
import java.util.Map;

public class ShoppingCartTest {
    WebDriver driver;
    HomePage homePage;

    @BeforeClass
    public void setup() {
        driver = DriverManager.getDriver();
        homePage = new HomePage(driver);
    }
    @Test
    public void testShoppingFlow() {


            homePage.openHomePage();
        try {
            Thread.sleep(15000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
//
            // Add from 3 categories
            CategoryPage children = homePage.openChildrenCategory();
            // לעצור ל-15 שניות

            ProductPage childernProduct = children.openFirstProduct();
            childernProduct.setSizeProduct("3-4Y");
            childernProduct.setQuantity(2);
            childernProduct.addToCart();

        CategoryPage baby = homePage.openBabyCategory();
        ProductPage babyProduct = baby.openFirstProduct();
        babyProduct.setSizeProduct("3-6M");
        babyProduct.setQuantity(1);
        babyProduct.addToCart();

        CategoryPage onlineOnly = homePage.openonlineOnlyCategory();
        ProductPage onlineOnlyProduct = onlineOnly.openFirstProduct();
        onlineOnlyProduct.setSizeProduct("6-12M");
        onlineOnlyProduct.setQuantity(1);
        onlineOnlyProduct.addToCart();

        homePage.openCart();
        // עגלה
        CartPage cart = new CartPage(driver);
        List<Map<String, String>> cartItems = cart.getCartItems();
        String totalPrice = cart.getTotalPrice();

        // בדיקה
        //Assert.assertTrue(cartItems.size() >= 3, "Cart should contain 3+ items");
        // כתיבה לקובץ Excel
         ExcelWriter.writeCartSummary("cart_results.xlsx", cartItems, totalPrice);

    }


    @AfterClass
    public void tearDown() {
        DriverManager.quitDriver();
    }

}

package tests;

import org.testng.Assert;
import org.testng.annotations.*;
import org.openqa.selenium.WebDriver;
import pages.CancelOrderPage;
import utils.DriverManager;

public class CancelOrderTest {

    WebDriver driver;
    CancelOrderPage page;

    @BeforeClass
    public void setup() {
        driver = DriverManager.getDriver();
        page = new CancelOrderPage(driver);
        driver.get("https://www.golfkids.co.il/customer-service/cancel-order/");
    }

    @BeforeMethod
    public void resetForm() {
        page.clearAllFields();
    }

    @AfterMethod
    public void waitBetweenTests() throws InterruptedException {
        Thread.sleep(5000); // 10 שניות
    }
    // 1. שדות חובה – שליחה ריקה
    @Test
    public void testRequiredFields() {
        page.clickSubmit();
        Assert.assertTrue(page.hasErrors(), "Expected validation errors but found none");
    }

    // 2. בדיקת שם פרטי עם ספרות/סימנים
    @Test
    public void testInvalidFirstName() {
        page.enterFirstName("Avi123");
        page.clickSubmit();
        Assert.assertTrue(page.hasErrors());
    }

    // 3. בדיקת שם משפחה לא תקין
    @Test
    public void testInvalidLastName() {
        page.enterLastName("@Levy");
        page.clickSubmit();
        Assert.assertTrue(page.hasErrors());
    }

    // 4. טלפון קצר מדי
    @Test
    public void testShortPhone() {
        page.enterPhone("05012");
        page.clickSubmit();
        Assert.assertTrue(page.hasErrors());
    }

    // 5. טלפון עם אותיות
    @Test
    public void testPhoneWithLetters() {
        page.enterPhone("050ABC7890");
        page.clickSubmit();
        Assert.assertTrue(page.hasErrors());
    }

    // 6. אימייל ללא @
    @Test
    public void testInvalidEmailMissingAt() {
        page.enterEmail("avigail.com");
        page.clickSubmit();
        Assert.assertTrue(page.hasErrors());
    }

    // 7. אימייל ללא .com
    @Test
    public void testInvalidEmailMissingDot() {
        page.enterEmail("avigail@gmail");
        page.clickSubmit();
        Assert.assertTrue(page.hasErrors());
    }

    // 8. בדיקה שאין אפשרות לשלוח בלי לבחור סיבה
    @Test
    public void testReasonIsRequired() {
        page.enterFirstName("Avigail");
        page.enterLastName("Levy");
        page.enterPhone("0501234567");
        page.enterEmail("test@gmail.com");
        page.enterMessage("ביטול הזמנה");
        // בכוונה לא בוחרת reason
        page.clickSubmit();
        Assert.assertTrue(page.hasErrors());
    }

    // 9. בדיקת אורך הודעה קצרה מדי
    @Test
    public void testMessageTooShort() {
        page.enterMessage("Hi");
        page.clickSubmit();
        Assert.assertTrue(page.hasErrors());
    }

    // 10. בדיקת מצליח – כל הנתונים תקינים
    @Test
    public void testValidFormSubmitsSuccessfully() {
        page.enterFirstName("Avigail");
        page.enterLastName("Levy");
        page.enterPhone("0507867543");
        page.enterEmail("avigail6282@gmail.com");
        page.selectReason("התחרטתי");
        page.enterMessage("אני מבקשת לבטל את ההזמנה עקב שינוי בתוכנית");
        page.clickSubmit();

        String msg = page.getSuccessMessage();
        Assert.assertTrue(msg.contains("נשלחה"));
    }

    @AfterClass
    public void tearDown() {
        DriverManager.quitDriver();
    }
}

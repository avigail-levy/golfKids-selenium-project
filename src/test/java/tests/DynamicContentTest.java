package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import pages.DynamicContent;

public class DynamicContentTest {

    private WebDriver driver;
    private DynamicContent dynamicContent;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        dynamicContent = new DynamicContent(driver);
    }

    @Test
    public void testDynamicContentChange() throws InterruptedException {

        driver.get("https://www.golfkids.co.il/");

        // צילום מסך לפני שינוי התוכן
        dynamicContent.takeScreenshot("before_change");

        // הפעולה שמשנה את הדף – לחיצה על צור קשר
        dynamicContent.clickContact();

        // המתנה שהדף ישתנה באמת
        dynamicContent.waitForDynamicChange();

        // צילום מסך אחרי השינוי
        dynamicContent.takeScreenshot("after_change");

        // עצירה קצרה כדי להראות תוצאה למורה
        Thread.sleep(3000);
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}

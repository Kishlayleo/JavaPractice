package AutomationPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SeleniumTestNG {
	
	WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://example.com");
    }

    @Test
    public void verifyTitle() {
        String title = driver.getTitle();

        // Assertion
        Assert.assertTrue(
            title.contains("Example"),
            "Title does not contain expected text. Actual title: " + title
        );
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

}

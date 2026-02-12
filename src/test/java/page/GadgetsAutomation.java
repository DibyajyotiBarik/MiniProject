package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.Objects;

public class GadgetsAutomation extends CommonCode {

    WebDriver driver;
    CommonCode obj = new CommonCode();

    @Test(priority = 1)
    void start() {
        driver = new ChromeDriver();
        obj.maximizeWindow(driver);
        obj.implicitWait(driver);
        obj.openUrl(driver, "https://www.snapdeal.com/");
        String actualUrl = driver.getCurrentUrl();
        Assert.assertTrue(actualUrl.contains("https://www.snapdeal.com/"), "URL does not contain snapdeal.com");
        System.out.println("Test -1 Started");
    }

    @Test(priority = 2)
    void filtering() throws InterruptedException {
        obj.implicitWait(driver);

        // POM Initialization
        SnapdealPage page = new SnapdealPage(driver);

        // Search for Bluetooth headphones using Getter method
        obj.search(page.getSearchBox(), "Bluetooth headphone");


        // validation for Title
        String title = driver.getTitle();
        if(title != null) {
            System.out.println("Page Title: " + title);
        }

        // Click Sort Dropdown
        page.getSortDropdown().click();
        Thread.sleep(1000);

        // Click Popularity
        page.getSortPopularityOption().click();
        Thread.sleep(2000);

        // Apply price filter
        obj.applyPriceFilter(
                page.getMinPriceInput(),
                page.getMaxPriceInput(),
                page.getPriceGoButton(),
                700,
                1400
        );

        Thread.sleep(2000);

        // Validate the results exist
        Assert.assertFalse(page.getProductTitles().isEmpty(), "Filter returned zero results!");

        // Print products
        obj.printFirstFiveProducts(page);
    }

    @Test(priority = 3)
    void Quiting() throws InterruptedException {
        System.out.println("Test 3: Quitting");
        Thread.sleep(2000);
        if (driver != null) {
            obj.quitDriver(driver);
        }
    }
}
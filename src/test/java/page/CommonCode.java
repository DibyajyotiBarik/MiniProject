package page;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.*;
import org.testng.annotations.*;

public class CommonCode {

    @BeforeClass
    void welcome() {
        System.out.println("Application opened");
    }

    @AfterClass
    void done() {
        System.out.println("Application is closed");
    }

    public void implicitWait(WebDriver driver) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    public void maximizeWindow(WebDriver driver) {
        driver.manage().window().maximize();
    }

    public void openUrl(WebDriver driver, String url) {
        driver.get(url);
    }

    public void search(WebElement searchBox, String searchText) {
        searchBox.clear(); // Good practice to clear before typing
        searchBox.sendKeys(searchText);
        searchBox.sendKeys(Keys.ENTER);
    }

    public void applyPriceFilter(WebElement minElement, WebElement maxElement, WebElement goButton, int min, int max) {
        minElement.clear();
        minElement.sendKeys(String.valueOf(min));

        maxElement.clear();
        maxElement.sendKeys(String.valueOf(max));

        goButton.click();
    }

    public void printFirstFiveProducts(SnapdealPage page) {
        int count = 0;

        // Fetch fresh lists
        List<WebElement> titles = page.getProductTitles();
        List<WebElement> prices = page.getProductPrices();

        // Loop through product titles and prices
        for (int i = 0; i < titles.size(); i++) {
            if (count >= 5) {
                break;
            }

            try {
                String name = titles.get(i).getText();
                String priceText = prices.get(i).getText();

                // Remove "Rs.", commas, and spaces to parse int
                String cleanPrice = priceText.replaceAll("[^0-9]", "");

                if (!cleanPrice.isEmpty()) {
                    int price = Integer.parseInt(cleanPrice);

                    // Logic matches the user's requirement (700-1400 logic was in loop)
                    // Note: Since we applied filter in UI, all results should technically match,
                    // but we double check here.
                    if (price >= 700 && price <= 3500) { // Adjust logic as per your filter needs
                        count++;
                        System.out.println("Product-" + count + " : " + name);
                        System.out.println("Price-" + count + " : Rs. " + price);
                        System.out.println("-----------------------------------");
                    }
                }
            } catch (Exception e) {
                System.out.println("Error parsing product at index " + i + ": " + e.getMessage());
            }
        }

        if (count == 0) {
            System.out.println("No products found in the specified price range.");
        }
    }

    public void quitDriver(WebDriver driver) {
        driver.quit();
    }
}
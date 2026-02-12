package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class SnapdealPage {

    WebDriver driver;

    // Define Locators By instead of WebElement to avoid NullpointerException
    private By searchBoxLocator = By.id("search-box-input"); // Updated to the main input ID
    private By sortDropdownLocator = By.xpath("//div[contains(@class, 'sort-drop')]");
    private By sortPopularityLocator = By.cssSelector( "ul.sort-value > li:nth-child(2)"); // More stable locator
    private By minPriceLocator = By.name("fromVal");
    private By maxPriceLocator = By.name("toVal");
    private By goButtonLocator = By.xpath("//div[contains(@class, 'price-go-arrow')]");
    private By productTitlesLocator = By.xpath("//p[@class='product-title']");
    private By productPricesLocator = By.xpath("//span[contains(@class,'product-price')]");

    // Constructor
    public SnapdealPage(WebDriver driver) {
        this.driver = driver;
    }

    // Create Methods to return WebElements

    public WebElement getSearchBox() {
        return driver.findElement(searchBoxLocator);
    }

    public WebElement getSortDropdown() {
        return driver.findElement(sortDropdownLocator);
    }

    public WebElement getSortPopularityOption() {
        return driver.findElement(sortPopularityLocator);
    }

    public WebElement getMinPriceInput() {
        return driver.findElement(minPriceLocator);
    }

    public WebElement getMaxPriceInput() {
        return driver.findElement(maxPriceLocator);
    }

    public WebElement getPriceGoButton() {
        return driver.findElement(goButtonLocator);
    }

    public List<WebElement> getProductTitles() {
        return driver.findElements(productTitlesLocator);
    }

    public List<WebElement> getProductPrices() {
        return driver.findElements(productPricesLocator);
    }
}
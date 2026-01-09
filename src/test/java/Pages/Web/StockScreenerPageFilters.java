package Pages.Web;

import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;

public class StockScreenerPageFilters extends BasePage{
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public StockScreenerPageFilters(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }
    // Fund Type Dropdown
    private final By fundTypeLabel = By.xpath("//div[text()='Fund Type']");
    private final By fundTypeDropdownButton = By.xpath("//div[text()='Fund Type']/following-sibling::button");

    // Price Range Inputs
    private final By priceRangeLabel = By.xpath("//div[text()='Price Range']");
    private final By priceRangeMinInput = By.xpath("//div[text()='Price Range']/following-sibling::div//input[1]");
    private final By priceRangeMaxInput = By.xpath("//div[text()='Price Range']/following-sibling::div//input[2]");

    // Price Change Inputs
    private final By priceChangeLabel = By.xpath("//div[text()='Price Change']");
    private final By priceChangeMinInput = By.xpath("//div[text()='Price Change']/following-sibling::div//input[1]");
    private final By priceChangeMaxInput = By.xpath("//div[text()='Price Change']/following-sibling::div//input[2]");

    // Risk Level Buttons
    private final By riskLevelLabel = By.xpath("//div[text()='Risk Level']");
    private final By riskLevelLowButton = By.xpath("//div[text()='Risk Level']/following-sibling::div//button[div[text()='Low']]");
    private final By riskLevelMediumButton = By.xpath("//div[text()='Risk Level']/following-sibling::div//button[div[text()='Medium']]");
    private final By riskLevelHighButton = By.xpath("//div[text()='Risk Level']/following-sibling::div//button[div[text()='High']]");

    // Footer Buttons
    private final By resetFiltersButton = By.xpath("//button[div[text()='Reset Filters']]");
    private final By cancelButton = By.xpath("//button[div[text()='Cancel']]");
    private final By applyButton = By.xpath("//button[div[text()='Apply']]");


    public void validateFilters(){
        // Validation Calls

        validateElement(fundTypeLabel, "fundTypeLabel");
        validateElement(fundTypeDropdownButton, "fundTypeDropdownButton");

        validateElement(priceRangeLabel, "priceRangeLabel");
        validateElement(priceRangeMinInput, "priceRangeMinInput");
        validateElement(priceRangeMaxInput, "priceRangeMaxInput");

        validateElement(priceChangeLabel, "priceChangeLabel");
        validateElement(priceChangeMinInput, "priceChangeMinInput");
        validateElement(priceChangeMaxInput, "priceChangeMaxInput");

        validateElement(riskLevelLabel, "riskLevelLabel");
        validateElement(riskLevelLowButton, "riskLevelLowButton");
        validateElement(riskLevelMediumButton, "riskLevelMediumButton");
        validateElement(riskLevelHighButton, "riskLevelHighButton");

        validateElement(resetFiltersButton, "resetFiltersButton");
        validateElement(cancelButton, "cancelButton");
        validateElement(applyButton, "applyButton");


    }

}

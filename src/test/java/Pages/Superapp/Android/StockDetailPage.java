package Pages.Superapp.Android;

import com.shaft.driver.SHAFT;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class StockDetailPage {
    Report.ReportManager ReportManager;
    private final SHAFT.GUI.WebDriver driver;


    /// constructor ///
    public StockDetailPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    private final By compareButton =By.xpath("//android.widget.TextView[@content-desc=\"Compare\"]");
    private final By fiveDay = By.xpath("//android.widget.TextView[@content-desc=\"5 Days\"]");
    private final By threeMonths = By.xpath("//android.widget.TextView[@content-desc=\"3 Months\"]");
    private final By oneMonth = By.xpath("//android.widget.TextView[@content-desc=\"1 Month\"]");
    private final By oneDay = By.id("com.alrajhicapital:id/1_d");
    private final By marketDepth = By.id("com.alrajhicapital:id/marketdepth");
    private final By quantityInput = By.id("com.alrajhicapital:id/trade_pad_quantity_input");
    private final By investTab = By.id("com.alrajhicapital:id/if_invest_sell_tab_invest_button");
    private final By investButton = By.id("com.alrajhicapital:id/am_compare_invest");
    private final By investButton1 = By.id("com.alrajhicapital:id/am_compare_invest_1");
    private final By overview = By.xpath("//android.widget.TextView[@content-desc=\"Overview\"]");
    private final By priceRange = By.xpath("//android.widget.TextView[@content-desc=\"Price Range\"]");
    private final By viewMore = By.xpath("//android.widget.TextView[@content-desc=\"View More\"]");
    private final By placeOrderTwo = By.xpath("(//android.widget.TextView[@content-desc=\"Place order\"])[2]");
    private final By placeOrderOne = By.xpath("(//android.widget.TextView[@content-desc=\"Place order\"])[1]");

    public boolean validatePresenceOfElementsForInvestmentFunds(){
        if(driver.element().isElementDisplayed(investButton) &&driver.element().isElementDisplayed(investButton1) ){
            return true;
        }
        return false;
    }

    public boolean validatePresenceOfElements(){
        if(driver.element().isElementDisplayed(placeOrderTwo) &&driver.element().isElementDisplayed(placeOrderOne) ){
            return true;
        }
        return false;
    }
    public boolean clickInvestFirstFund(){
        driver.touch().tap(investButton);
        return driver.element().isElementDisplayed(investTab);
    }
    public boolean clickPlaceOrderFirst(){
        driver.touch().tap(placeOrderOne);
        return driver.element().isElementDisplayed(quantityInput);
    }


    @Step("Click on Compare Rights")
    public StockDetailPage clickOnCompareButton() {
        driver.touch().tap(compareButton);
        Report.ReportManager.LogResult("micPass", "click on Compare button", "Comapre button Clicked Successfully");
        return this;
    }
}

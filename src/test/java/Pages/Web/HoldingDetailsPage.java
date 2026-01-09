package Pages.Web;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;

public class HoldingDetailsPage  extends BasePage{
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public HoldingDetailsPage(SHAFT.GUI.WebDriver driver) {
        super(driver);
        this.driver = driver;
    }
    private final By sortInHolding = By.id("ascending");
    private final By sortingAscending = By.id("sorting-list-item-ascending");
    private final By sortingQuantity = By.id("sorting-list-item-quantity");
    private final By sortingSectors = By.id("sorting-list-item-by_sectors");
    private final By sortingMarketValue = By.id("sorting-list-item-market_value");
    private final By sortingTopGainers = By.id("sorting-list-item-top_gainers");
    private final By sortingTopLosers = By.id("sorting-list-item-top_losers");
    private final By alertForStock = By.id("undefinedmenu-item-Add Alert-button");
    private final By tradableForStock = By.id("undefinedmenu-item-Tradable Rights-button");
    private final By tradeForStock = By.id("undefinedmenu-item-Trade-button");
    private final By alertPopup = By.xpath("//p[contains(text(),'Create alert')]");
    public void clickTradeForStock(){
        webClick(tradeForStock);
        BaseTest.executionStatus = "Success";
    }

    public void clickTradableForStock(){
        webClick(tradableForStock);
        BaseTest.executionStatus = "Success";
    }

    public void clickThreeDotForStock(String stockNumber){
        webClick(By.id(stockNumber+"-sm-drop-down-menu-button"));
        validateElement(alertForStock, "Add Alert is shown in list.");
    }

    public void clickAddAlertForStock(){
        webClick(alertForStock);
        validateElement(alertPopup, "Create Alert popup is shown.");
    }
    public void clickSortingOnHolding(){
        webClick(By.xpath("//div[@data-testid='sm_holdings_table']/../div[1]//i/.."));
//        webClick(sortInHolding);
        ReportManager.LogResult("micPass", "Sort button clicked for holding.", "Click Successful");

        validateElement(sortingAscending, "Ascending is shown in list.");
        validateElement(sortingQuantity, "Qunatity is shown in list.");
        validateElement(sortingSectors, "Sectors is shown in list.");
        validateElement(sortingMarketValue, "Market Value is shown in list.");
        validateElement(sortingTopGainers, "Top Gainer is shown in list.");
        validateElement(sortingTopLosers, "Top Losers is shown in list.");
        BaseTest.executionStatus = "Success";
    }


}

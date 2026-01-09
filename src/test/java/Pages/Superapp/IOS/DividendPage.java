package Pages.Superapp.IOS;

import Helper.utils;
import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import junit.framework.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;
import java.util.function.Function;

public class DividendPage {
    private SHAFT.GUI.WebDriver driver;

    public DividendPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    //////////// Locators /////////////

    private final By noDividendTxt = AppiumBy.xpath("//*[@label=\"No Dividends Currently Exists in this Portfolio\"]");

    private final By searchBar = AppiumBy.accessibilityId("com.alrajhicapital:id/search_bar_view_container");

    private final By myStocks = AppiumBy.accessibilityId("My Stocks");

    private final By noResultsFound = AppiumBy.xpath("//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/text_press\" and @label=\"No results found\"]");

    private final By calculateDividend = AppiumBy.accessibilityId("com.alrajhicapital:id/calculate_dividend");

    private final By stockQuantity = AppiumBy.accessibilityId("com.alrajhicapital:id/stock_quantity_input");

    private final By actualTotalAmount = AppiumBy.accessibilityId("com.alrajhicapital:id/total_amount");

    private final By dividendPerStock = AppiumBy.accessibilityId("com.alrajhicapital:id/subtitle_1");

    private final By totalQuantity = AppiumBy.accessibilityId("com.alrajhicapital:id/total_quantity");

    private final By clearSearchBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/saudi_search_bar_clear_icon");

    private By stockCard(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/stock_card_" + index);
    }

    private By stockArrow(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/stock_" + index + "_0_0_press");
    }

    private By stockSymbol(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/stock_" + index + "_0_0_symbol");

    }

    private By portfoliosPills(int index){
        return AppiumBy.accessibilityId("com.alrajhicapital:id/if_dividend_list_pill_"+String.valueOf(index));
    }
    private By dividendCard(int index){
        return AppiumBy.accessibilityId("com.alrajhicapital:id/dividend_item_"+String.valueOf(index));
    }
    private By productNumber(int index){
        return AppiumBy.accessibilityId("com.alrajhicapital:id/fund_symbol_"+String.valueOf(index));
    }
    private By dividendDate(int index){
        return AppiumBy.accessibilityId("com.alrajhicapital:id/dividend_date_"+String.valueOf(index));
    }
    private By dividendAmount(int index){
        return AppiumBy.accessibilityId("com.alrajhicapital:id/dividend_value_"+String.valueOf(index));
    }

    //////////// Actions //////////////

    @Step("verify on no dividend text")
    public DividendPage verifyNoDividendExists() {
        driver.element().verifyThat(noDividendTxt).exists().perform();
        ReportManager.LogResult("micPass", "verify on no dividend text", "verified Successfully");
        return this;
    }
    @Step("click on portfolio")
    public DividendPage clickOnPortfolio(int index) {
        driver.element().click(portfoliosPills(index));
        ReportManager.LogResult("micPass", "click on portfolio", "clicked Successfully");
        return this;
    }
    @Step("verify on dividend list")
    public DividendPage verifyOnDividendList(int index) {
        driver.element().assertThat(dividendCard(index)).exists().perform();
        driver.element().assertThat(productNumber(index)).exists().perform();
        driver.element().assertThat(dividendDate(index)).exists().perform();
        driver.element().assertThat(dividendAmount(index)).exists().perform();
        ReportManager.LogResult("micPass", "verify on dividend list", "verified Successfully");
        return this;
    }


    @Step("Check for the presence of search field")
    public DividendPage verifySearchField() {
        driver.element().verifyThat(searchBar).exists().perform();
        ReportManager.LogResult("micPass", "search field exists", "verified Successfully");
        return this;
    }


    @Step("search for stock dividend")
    public DividendPage searchOnStock(String index) {
//        if (driver.element().isElementDisplayed(noResultsFound)) {
//            ReportManager.LogResult("micPass", "No Results Found", "No Results Found");
//            return this;
//        }
        String cardNumber = driver.element().getText(stockSymbol(index));
        driver.element().verifyThat(searchBar).exists().perform();
        driver.element().type(searchBar, cardNumber);
        driver.element().verifyThat(stockCard(index)).exists().perform();
        driver.element().click(clearSearchBtn);
        ReportManager.LogResult("micPass", "search for stock dividend", "verified Successfully");
        return this;
    }

    @Step("click on My Stocks Tab")
    public DividendPage clickOnMyStocks(String index) {
        driver.element().verifyThat(myStocks).exists().perform();
        driver.touch().tap(myStocks);
        if (driver.element().isElementDisplayed(noResultsFound)) {
            ReportManager.LogResult("micPass", "No Results Found", "No Results Found");
            return this;
        }
        String cardNumber = driver.element().getText(stockSymbol(index));
        driver.element().type(searchBar, cardNumber);
        driver.element().verifyThat(stockCard(index)).exists().perform();
        ReportManager.LogResult("micPass", "click on My Stocks Tab", "clicked Successfully");
        return this;
    }

    @Step("Show the Stock Details")
    public DividendPage clickOnStockArrow(String index) {
        utils.waitForElementToPresentBoolean(driver,stockArrow(index),120);
        driver.element().verifyThat(stockArrow(index)).exists().perform();
        driver.element().click(stockArrow(index));
//        driver.touch().tap(stockArrow(index));
        ReportManager.LogResult("micPass", "click on Stock Arrow", "clicked Successfully");
        return this;
    }

    @Step("Click On Calculate Dividend")
    public DividendPage clickOnCalculateDividend() {
        driver.element().verifyThat(calculateDividend).exists().perform();
        driver.touch().tap(calculateDividend);
        ReportManager.LogResult("micPass", "click on Calculate Dividend", "clicked Successfully");
        return this;
    }

    @Step("Verify total quantity as same as entered quantity")
    public DividendPage totalQtyEqualsEnteredQty(int index) {
        driver.element().verifyThat(stockQuantity).exists().perform();
        driver.element().typeAppend(stockQuantity, String.valueOf(index))
                .click(dividendPerStock);
        utils.waitForElementToPresentBoolean(driver,totalQuantity,120);
        String totalQuantityText = driver.element().getText(totalQuantity);

        Assert.assertEquals(totalQuantityText, String.valueOf(index), "Values do not match!");

        ReportManager.LogResult("micPass", "Verify total quantity", "Verified successfully");
        return this;
    }


    @Step("Verify total amount calculation")
    public DividendPage totalAmountCalculation(int index) {
        driver.element().verifyThat(stockQuantity).exists().perform();
        driver.element().type(stockQuantity, String.valueOf(index));
        String totalQuantityText = driver.element().getText(totalQuantity);
        String dividendPerStockText = driver.element().getText(dividendPerStock);
        String actualTotalAmountText = driver.element().getText(actualTotalAmount);

        double totalQuantity = Double.parseDouble(totalQuantityText.replaceAll("[^\\d.]", ""));
        double dividend = Double.parseDouble(dividendPerStockText.replaceAll("[^\\d.]", ""));
        double actualTotalAmountValue = Double.parseDouble(actualTotalAmountText.replaceAll("[^\\d.]", ""));

        double expectedTotalAmount = totalQuantity * dividend;

        Assert.assertEquals("Values do not match!", expectedTotalAmount, actualTotalAmountValue, 0.01);

        ReportManager.LogResult("micPass", "Verify total amount calculation", "Verified successfully");
        return this;
    }



}



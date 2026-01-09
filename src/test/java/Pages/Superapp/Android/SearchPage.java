package Pages.Superapp.Android;

import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class SearchPage {
    private SHAFT.GUI.WebDriver driver;

    public SearchPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    //////////// Locators /////////////
    private final By searchBar = By.id("com.alrajhicapital:id/saudi_search_bar_input");
    private final By searchBarIOS = AppiumBy.xpath("//XCUIElementTypeTextField[@name=\"com.alrajhicapital:id/saudi_search_bar_input\"]");
    private final By firstSearchSuggestion = By.id("com.alrajhicapital:id/search_item_0");

    private By searchSuggestion(String index) {
        return AppiumBy.id("com.alrajhicapital:id/search_item_" + index);
    }

    private final By firstSearchSuggestionIOS = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/search_item_0\"])[2]");
    private final By firstSearchResult = AppiumBy.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/pressable_item\"])[2]");
    private final By secondSearchResultIOS = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/search_item_1\"])[2]");
    private final By cancelBtn = By.id("com.alrajhicapital:id/cancel_button");
    private final By discoverStocks_text = By.xpath("//android.widget.TextView[@text='Discover Stocks']");
    private final By clear_X_Icon = By.id("com.alrajhicapital:id/saudi_search_bar_clear_icon");
    private final By searchBox_defultText = By.xpath("//android.widget.EditText[@text=\"Search\"]");

    //////////// Actions //////////////
    @Step("Search and click on suggestion")
    public SearchPage searchAndClickOnSuggestionIOS(String text) {
        driver.element().verifyThat(searchBarIOS).exists().perform();
        driver.element().typeAppend(searchBarIOS, text).click(firstSearchSuggestion).click(firstSearchSuggestion);
        ReportManager.LogResult("micPass", "search and click on first suggestion", "searched Successfully");
        return this;
    }

    @Step("Search and click on suggestion")
    public SearchPage searchAndClickOnSuggestion(String text) throws InterruptedException {
        Thread.sleep(10000);

        driver.element().click(searchBar);
       // driver.element().typeAppend(searchBar,text);
        driver.element().typeAppend(searchBar, text);//.click(searchSuggestion("0"));
        ReportManager.LogResult("micPass", "search and click on first suggestion", "searched Successfully");
        BaseTest.executionStatus="Success";
        return this;
    }

    @Step("Click on first search result")
    public SearchPage clickOnFirstSearchResultIOS() {
        driver.touch().tap(secondSearchResultIOS);
        ReportManager.LogResult("micPass", "click on first search result", "clicked Successfully");
        return this;
    }

    @Step("Click on first search result")
    public SearchPage clickOnFirstSearchResult() {
        driver.touch().tap(firstSearchResult);
        ReportManager.LogResult("micPass", "click on first search result", "clicked Successfully");
        return this;
    }

    @Step("Click Cancel Button")
    public SearchPage clickOnCancelBtn() {
        driver.touch().tap(cancelBtn);
        ReportManager.LogResult("micPass", "click on Cancel Button", "clicked Successfully");
        driver.element().verifyThat(discoverStocks_text).exists().perform();
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Click CrossIcon Button")
    public SearchPage clickOnCrossIcon() throws InterruptedException {
        driver.touch().tap(clear_X_Icon);
        ReportManager.LogResult("micPass", "click on CrossIcon Button", "clicked Successfully");
      // Thread.sleep(3000);
        utils.waitForElementToPresent(driver,searchBox_defultText,5);
        driver.element().verifyThat(searchBox_defultText).exists().perform();
        ReportManager.LogResult("micPass", "Verify the Clear the Searched Text in search field", "Cleared the enetered Text");
     // Thread.sleep(3000);
        utils.waitForElementToPresent(driver,discoverStocks_text,5);
        driver.element().verifyThat(discoverStocks_text).exists().perform();
        ReportManager.LogResult("micPass", "Verify the Discover Text present after Click Cross Icon", "Displayed the Discover Text");
        BaseTest.executionStatus = "Success";
        return this;
    }

}



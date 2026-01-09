package Pages.Superapp.IOS;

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
    private final By searchBar = AppiumBy.accessibilityId("com.alrajhicapital:id/saudi_search_bar_input");
    private final By searchBarIOS = AppiumBy.accessibilityId("com.alrajhicapital:id/search_bar_view_container");
    private final By firstSearchSuggestion = AppiumBy.accessibilityId("com.alrajhicapital:id/search_item_0");
    private By searchSuggestion(String index){
       return AppiumBy.accessibilityId("com.alrajhicapital:id/search_item_"+index);
    }
    private final By firstSearchSuggestionIOS = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/search_item_0\"])[2]");
    private final By firstSearchResult = AppiumBy.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/pressable_item\"])[2]");
    private final By secondSearchResultIOS = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/search_item_1\"])[2]");
private final By cancelBtn= AppiumBy.accessibilityId("com.alrajhicapital:id/cancel_button");

    //////////// Actions //////////////
    @Step("Search and click on suggestion")
    public SearchPage searchAndClickOnSuggestionIOS(String text){
        driver.element().verifyThat(searchBarIOS).exists().perform();
        driver.element().typeAppend(searchBarIOS,text).click(firstSearchSuggestion).click(firstSearchSuggestion);
        ReportManager.LogResult("micPass","search and click on first suggestion","searched Successfully");
        return this;
    }
     @Step("Search and click on suggestion")
    public SearchPage searchAndClickOnSuggestion(String text){
        driver.element().typeAppend(searchBar,text);//.click(searchSuggestion("0"));
        ReportManager.LogResult("micPass","search and click on first suggestion","searched Successfully");
        return this;
    }
    @Step("Click on first search result")
    public SearchPage clickOnFirstSearchResultIOS(){
        driver.touch().tap(secondSearchResultIOS);
        ReportManager.LogResult("micPass","click on first search result","clicked Successfully");
        return this;
    }
    @Step("Click on first search result")
    public SearchPage clickOnFirstSearchResult(){
        driver.touch().tap(firstSearchResult);
        ReportManager.LogResult("micPass","click on first search result","clicked Successfully");
        return this;
    }

    public SearchPage clickOnCancelBtn(){
        driver.touch().tap(cancelBtn);
        ReportManager.LogResult("micPass","click on Cancel Button","clicked Successfully");
        return this;
    }

}



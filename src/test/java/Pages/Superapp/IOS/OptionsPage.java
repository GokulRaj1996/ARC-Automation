package Pages.Superapp.IOS;

import Helper.utils;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;

public class OptionsPage {

    private SHAFT.GUI.WebDriver driver;

    public OptionsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }
    private final By stockDetails = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/pressable_item\" and @label=\"Stock Details\"]");
//    private final By stockDetails = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/pressable_item\" and @label=\"Options\"]");
    private final By trd_btn = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/view_item\" and @label=\"Trade\"]");
    private final By longcall_pill = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/-\" and @label=\"Long Call currently selected\"]");
    private final By longput_pill = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/-\" and @label=\"Long Put \"]");
    private final By covered_pill = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/-\" and @label=\"Covered Call \"]");
//    private final By select_optiontype = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/view_item\"])[46]/XCUIElementTypeOther[2]");
    private final By select_optiontype = AppiumBy.accessibilityId("com.alrajhicapital:id/_ib_strategy_dropdown_dropdown");
    private final By cashcovered_short_put_pill = AppiumBy.xpath("//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/-\" and @label=\"Cash Covered Short Put \"]");
    private final By firstStockStrikeText = AppiumBy.id("com.alrajhicapital:id/strike_text0");
    private final By covered_call = AppiumBy.id("com.alrajhicapital:id/list_item_3");
    private final By cash_covered_shortput = AppiumBy.id("com.alrajhicapital:id/list_item_2");
    private final By longPut = AppiumBy.id("com.alrajhicapital:id/list_item_1");
    private final By longcall = AppiumBy.id("com.alrajhicapital:id/list_item_0");

    @Step("Click stockDetails")
    public OptionsPage clickStockDetails() {
        driver.touch().tap(stockDetails);
        Report.ReportManager.LogResult("micPass", "select stockDetails", "select Successfully");
        return this;
    }

    public OptionsPage selectcash_covered_shortput() throws InterruptedException {
        Thread.sleep(1000);
//        try{
//            driver.touch().tap(AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/view_item\"])[46]/XCUIElementTypeOther[2]"));
//        }catch (NoSuchElementException e){
//            System.out.println(e.getMessage());
//            driver.touch().tap(select_optiontype);
//        }

        utils.tapOnElement(driver,select_optiontype,5);

        Report.ReportManager.LogResult("micPass", "select option type", "select Successfully");
        driver.element().verifyThat(cash_covered_shortput).exists().perform();
        driver.touch().tap(cash_covered_shortput);
        Report.ReportManager.LogResult("micPass", "select cash Covered Short Put", "select Successfully");

        return this;
    }

    @Step("Click stockDetails")
    public OptionsPage selectFirstStock() {
        driver.touch().tap(firstStockStrikeText);
        Report.ReportManager.LogResult("micPass", "select firstStockStrikeText", "select Successfully");
        return this;
    }
    @Step("Click trade btn")
    public OptionsPage clickTradeBtn() {
        driver.touch().tap(trd_btn);
        Report.ReportManager.LogResult("micPass", "trade btn click", "click Successfully");
        return this;
    }




}

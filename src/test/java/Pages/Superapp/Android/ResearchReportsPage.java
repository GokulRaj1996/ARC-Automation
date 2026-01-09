package Pages.Superapp.Android;

import Helper.utils;
import Report.ReportManager;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.time.LocalDate;

public class ResearchReportsPage {
    Report.ReportManager ReportManager;
    private SHAFT.GUI.WebDriver driver;

    /// constructor ///
    public ResearchReportsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public static final By filter = By.id("com.alrajhicapital:id/search_right_icon_0");

    public static final By selectSectorDropDown = By.id("com.alrajhicapital:id/select_sector_dropdown");

    public static final By recommendedTypeDropDown = By.id("com.alrajhicapital:id/recommendation_type_dropdown");
    public static final By selectStockDropDown = By.id("com.alrajhicapital:id/select_stock_dropdown");
    public static final By recommendationDate = By.id("com.alrajhicapital:id/research_reports_recommendation_date_input_end_icon");
    public static final By clearFilterButtn = By.id("com.alrajhicapital:id/clear_filter");
public static final By searchButton=By.id("com.alrajhicapital:id/get_started_5_1_title");
    public By selct_RecommendedType(int index) {
        return By.id("com.alrajhicapital:id/list_item_" + index);
    }

    public By selct_Sector(int index) {
        return By.id("com.alrajhicapital:id/list_item_" + index);
    }

    public By select_Stock(int index) {
        return By.id("com.alrajhicapital:id/list_item_" + index);
    }


    @Step("Click selectSectorDropDown and Select Sector")
    public ResearchReportsPage clickOnSelectSectorDropDownAndSelectSector(int index) throws InterruptedException {
        driver.touch().tap(selectSectorDropDown);
        Report.ReportManager.LogResult("micPass", "ClickOnSelectSectorDropDown", "Clicked On SelectSectorDropDown Successfully");
        driver.touch().tap(selct_Sector(index));
        Report.ReportManager.LogResult("micPass", "Select the Sector", "Selected the Sector Successfully");
        return this;
    }

    @Step("Click selectStockDropDown and Select Stock")
    public ResearchReportsPage clickOnSelectStockDropDownAndSelectStock(int index) {
        driver.touch().tap(selectStockDropDown);
        Report.ReportManager.LogResult("micPass", "ClickOnSelectSectorDropDown", "Clicked On SelectSectorDropDown Successfully");
        driver.touch().tap(select_Stock(index));
        Report.ReportManager.LogResult("micPass", "Select the Stock", "Selected the Stock Successfully");
        return this;
    }

    @Step("Click selectRecomendedTypeDropDown and select RecomendedType")
    public ResearchReportsPage selectRecomendedTypeDropDownAndSelectRecomendedType(int index) throws InterruptedException {
        driver.touch().tap(recommendedTypeDropDown);
        Report.ReportManager.LogResult("micPass", "ClickOnRecomendedTypeDropDown", "Clicked On RecomendedtypeDropDown Successfully");
        driver.touch().tap(selct_RecommendedType(index));
        Report.ReportManager.LogResult("micPass", "Select the RecomemdedType", "Selected RecomemdedType Successfully");
        return this;
    }

    @Step("Click Clear Filter")
    public ResearchReportsPage clickOnClearFilter() {
        driver.touch().tap(clearFilterButtn);
        Report.ReportManager.LogResult("micPass", "ClickOnClearFilter", "Clicked On Clear Filter Successfully");

        return this;
    }
    @Step("Click On SearchButton")
    public ResearchReportsPage clickOnSearchButton() {
        driver.touch().tap(searchButton);
        Report.ReportManager.LogResult("micPass", "ClickOnSearchButton", "Clicked OnSearchButton Successfully");

        return this;
    }

    @Step("Click On Filter")
    public ResearchReportsPage clickOnFilter() throws InterruptedException {
         driver.touch().tap(filter);
       // utils.tapByLocation(driver, 947, 274);
        Report.ReportManager.LogResult("micPass", "ClickOnFilter", "Clicked On Filter Successfully");

        return this;
    }
}






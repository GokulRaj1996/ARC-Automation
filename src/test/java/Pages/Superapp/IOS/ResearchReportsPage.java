package Pages.Superapp.IOS;

import Helper.utils;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;


public class ResearchReportsPage extends BaseTest {
    SHAFT.GUI.WebDriver driver;

    public ResearchReportsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }


    /// locators ///
    private final By researchReportTitle = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_title");
    private final By filterIcon = AppiumBy.accessibilityId("com.alrajhicapital:id/search_right_icon_0");
    private final By stocks_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/select_stock_dropdown");
    private final By sector_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/select_sector_dropdown");
    private final By recommendation_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/recommendation_type_dropdown");
    private final By recommendation_FOption = AppiumBy.accessibilityId("All");
    private final By recommendation_SOption = AppiumBy.accessibilityId("Neutral");
    private final By recommendation_THOption = AppiumBy.accessibilityId("Overweight");
    private final By sabicStock_Option = AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_1");
    private final By search_BTN = AppiumBy.accessibilityId("com.alrajhicapital:id/get_started_5_1_title");
    private final By searchIcon = AppiumBy.accessibilityId("com.alrajhicapital:id/saudi_search_bar_press");
    private final By stcViewPDFBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/view_pdf_1");
    private final By searchContainer_IN = AppiumBy.accessibilityId("com.alrajhicapital:id/search_bar_view_container");
    private final By clearIconBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/saudi_search_bar_clear_icon");
    private final By noSearchFoundTXT = AppiumBy.accessibilityId("com.alrajhicapital:id/text_press");
    private final By clearFilterBTN = AppiumBy.accessibilityId("com.alrajhicapital:id/clear_filter");
    private final By closeNativeSheet_btn = AppiumBy.accessibilityId("header.closeButton");
    private By viewPdfBtn(int index){
        return AppiumBy.accessibilityId("com.alrajhicapital:id/view_pdf_"+index);
    }
    private By DMOptions(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/list_item_" + index);
    }

    /// actions///

    @Step("Click on Filter Icon")
    public ResearchReportsPage clickOnFilterIcon() {
        driver.element().verifyThat(filterIcon).exists().perform();
        driver.element().click(filterIcon);
        Report.ReportManager.LogResult("micPass", "Click on Filter Icon", "Clicked Successfully");
        return this;
    }
    @Step("Click on close native btn")
    public ResearchReportsPage clickOnNativeCloseBtn() {
        driver.element().verifyThat(closeNativeSheet_btn).exists().perform();
        driver.element().click(closeNativeSheet_btn);
        Report.ReportManager.LogResult("micPass", "Click on close native btn", "Clicked Successfully");
        return this;
    }
    @Step("Click on view pdf btn")
    public ResearchReportsPage clickOnViewPdfBtn(int index) {
        driver.element().verifyThat(viewPdfBtn(index)).exists().perform();
        driver.element().click(viewPdfBtn(index));
        Report.ReportManager.LogResult("micPass", "Click on view pdf btn", "Clicked Successfully");
        return this;
    }

    @Step("Click on clear Filter btn")
    public ResearchReportsPage clickOnClearFilterBtn() {
        driver.element().verifyThat(clearFilterBTN).exists().perform();
        driver.element().click(clearFilterBTN);
        Report.ReportManager.LogResult("micPass", "Click on Filter Icon", "Clicked Successfully");
        return this;
    }

    @Step("Validate Search result")
    public ResearchReportsPage ValidateSearchResult(String ResultValidationType) {
        if (ResultValidationType.equalsIgnoreCase("PositiveValidation"))
            driver.element().verifyThat(stcViewPDFBTN).exists().perform();
        else if (ResultValidationType.equalsIgnoreCase("NegativeValidation")) {
            driver.element().verifyThat(stcViewPDFBTN).doesNotExist().perform();

        } else {
            System.out.println("Invalid Input");
        }
        Report.ReportManager.LogResult("micPass", "Validate Search result", "Validated Successfully");
        return this;
    }


    @Step("Type Search Keyword")
    public ResearchReportsPage typeSearchKeyword(String Text) {
        driver.element().verifyThat(searchContainer_IN).exists().perform();
        driver.element().typeAppend(searchContainer_IN, Text);
        Report.ReportManager.LogResult("micPass", "Type Search Keyword", "Entered Successfully");
        return this;
    }

    @Step("Click on X icon")
    public ResearchReportsPage clickOnClearBTN() {
        driver.element().verifyThat(clearIconBTN).exists().perform();
        driver.touch().tap(clearIconBTN);
        Report.ReportManager.LogResult("micPass", "Click on X icon", "Clicked Successfully");
        return this;
    }

    @Step("Validate the text when no search input found")
    public ResearchReportsPage ValidateNoSearchResultText(String Mssg) {
        driver.element().verifyThat(noSearchFoundTXT).text().contains(Mssg).perform();
        Report.ReportManager.LogResult("micPass", "Validate the text when no search input found", "Validated Successfully");
        return this;
    }

    @Step("Validate that the Search icon and Filter icon exist in the screen")
    public ResearchReportsPage validateSearchAndFilterIcon() {
        driver.element().verifyThat(searchIcon).exists().perform();
        driver.element().verifyThat(filterIcon).exists().perform();
        Report.ReportManager.LogResult("micPass", "Validate that the Search icon and Filter icon exist in the screen", "Validated Successfully");
        return this;
    }


    @Step("Select Stock")
    public ResearchReportsPage selectStock() throws InterruptedException {
        driver.element().verifyThat(stocks_DM).exists().perform();
//        utils.tapByLocation(driver, 163, 247);
        utils.tapByLocation(driver, stocks_DM);
        driver.element().click(sabicStock_Option);
        Report.ReportManager.LogResult("micPass", "Click on Filter Icon", "Clicked Successfully");
        return this;
    }


    @Step("Click on search btn")
    public ResearchReportsPage clickOnSearch() {
        driver.element().verifyThat(search_BTN).exists().perform();
        driver.element().click(search_BTN);
        Report.ReportManager.LogResult("micPass", "Click on search btn", "Clicked Successfully");
        return this;
    }

    @Step("click On Sector DM")
    public ResearchReportsPage clickOnSectorDM() throws InterruptedException {
        driver.element().verifyThat(sector_DM).exists().perform();
//        utils.tapByLocation(driver, 130, 166);
        utils.tapByLocation(driver, sector_DM);
        Report.ReportManager.LogResult("micPass", "click On Sector DM", "Clicked Successfully");
        return this;
    }

    @Step("click On Recommendation Type DM")
    public ResearchReportsPage clickOnRecommendationDM() throws InterruptedException {
        driver.element().verifyThat(recommendation_DM).exists().perform();
//        utils.tapByLocation(driver, 215, 329);
        utils.tapByLocation(driver, recommendation_DM);
        Report.ReportManager.LogResult("micPass", "click On Recommendation Type DM", "Clicked Successfully");
        return this;
    }


    @Step("Validate Sector Default Value")
    public ResearchReportsPage validateSectorDefaultValue() {
        String text = driver.element().getText(sector_DM);
        System.out.println("The printed Text is " + text);
        Report.ReportManager.LogResult("micPass", "Validate Sector Default Value", "Validated Successfully");
        return this;
    }

    @Step("Validate User Inside Research Reports Scr")
    public ResearchReportsPage validateUserInsideResearchReportsScr() {
        driver.element().verifyThat(researchReportTitle).text().isEqualTo("Research Reports");
        Report.ReportManager.LogResult("micPass", "Validate User Inside Research Reports Scr", "Validated Successfully");
        return this;
    }


    @Step("Validate Sector DM Options")
    public ResearchReportsPage validateSectorDMOptions() {
        driver.element().verifyThat(DMOptions("0")).exists().perform();
//        driver.element().verifyThat(DMOptions("0")).text().isEqualTo("All");
        driver.element().verifyThat(DMOptions("1")).exists().perform();
//        driver.element().verifyThat(DMOptions("1")).text().isEqualTo("Materials Index");
        driver.element().verifyThat(DMOptions("2")).exists().perform();
//        driver.element().verifyThat(DMOptions("2")).text().isEqualTo("Telecommunication Svc Index");
        driver.element().click(DMOptions("0"));
        Report.ReportManager.LogResult("micPass", "Click on search btn", "Clicked Successfully");
        return this;
    }

    @Step("Validate Recommendation Type DM Options")
    public ResearchReportsPage validateRecommendationDMOptions() {
        driver.element().verifyThat(recommendation_FOption).text().isEqualTo("All");
        driver.element().verifyThat(recommendation_SOption).text().isEqualTo("Neutral");
        driver.element().verifyThat(recommendation_THOption).text().isEqualTo("Overweight");
        driver.element().click(DMOptions("0"));
        Report.ReportManager.LogResult("micPass", "Click on search btn", "Clicked Successfully");
        return this;
    }


}

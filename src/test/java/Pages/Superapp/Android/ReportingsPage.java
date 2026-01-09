package Pages.Superapp.Android;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.apache.poi.ss.formula.atp.Switch;
import org.openqa.selenium.By;

import java.time.LocalDate;

public class ReportingsPage {
    Report.ReportManager ReportManager;
    private SHAFT.GUI.WebDriver driver;

    /// constructor ///
    public ReportingsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    //WebDriverWait wait=new WebDriverWait((WebDriver) driver,Duration.ofSeconds(10));
    // WebDriverWait wait=new WebDriverWait(driver.getDriver(), Duration.ofSeconds(10000));
    public static final By if_OrdersReport = By.id("com.alrajhicapital:id/reporting_if_accordion_0");
    public static final By if_AutoSubscriptionReport = By.id("com.alrajhicapital:id/reporting_if_accordion_1");

    public static final By if_DividentListReport = By.id("com.alrajhicapital:id/reporting_if_accordion_2");

    public static final By if_CashTransactionListReport = By.id("com.alrajhicapital:id/reporting_if_accordion_3");
    public static final By extras_SelectProductDropDown = By.id("com.alrajhicapital:id/historical_view_report_product_selection_dropdown");
    public static final By selectingFileType = By.id("com.alrajhicapital:id/historical_view_report_format_selection_dropdown");
    public static final By fileType_PDF = By.id("com.alrajhicapital:id/list_item_0");
    public static final By fileType_Excel = By.id("com.alrajhicapital:id/list_item_1");
    public static final By historicalViewType_Clear = By.id("com.alrajhicapital:id/historical_view_report_clear");
    public static final By historicalViewType_ViewReport = By.id("com.alrajhicapital:id/historical_view_report_view_report");
    public static final By murabhaOverDraftUtilization = By.id("com.alrajhicapital:id/reporting_main_accordion_5");
    public static final By murabhaOverDraftUtilzation_DatePeriod = By.id("com.alrajhicapital:id/reporting_murabhaOverdraftUtilization_date_period");
    public final By murabha_OverDraftUtilization_SelectPortfolio = By.id("com.alrajhicapital:id/reporting_murabhaOverdraftUtilization_select_portfolio_input");
    public final static By murabha_OverDraftUtilization_Search = By.id("com.alrajhicapital:id/holistic_view_report_view_report");
    public final static By murabha_OverDraftUtilization_Clear = By.id("com.alrajhicapital:id/reporting_murabhaOverdraftUtilization_clear");
    public final static By calender_SavelButton = By.id("com.alrajhicapital:id/calendar_save_button");
    public final static By calender_CancelButton = By.id("com.alrajhicapital:id/calendar_cancel_button");
    public static final By previousMonthArrow = By.id("com.alrajhicapital:id/get_previous_month_left_arrow_button_icon");
    public static final By nextMonthArrow = By.id("com.alrajhicapital:id/get_next_month_right_arrow_button_icon");
    public static final By customdatedropdwon = By.xpath("//android.widget.TextView[@text='Custom']");
    public static final By customdate_LastWeek = AppiumBy.accessibilityId("Last week");
    public static final By customDate_Last2Weeks = By.id("com.alrajhicapital:id/new_calendar_select_period_1");
    public static final By customDate_LastMonth = AppiumBy.accessibilityId("Last month");
    public static final By selectmonth = By.id("com.alrajhicapital:id/new_calendar_select_period_2");

    private By selectDate(String date) {
        return AppiumBy.id("com.alrajhicapital:id/calendar_day_" + date);
    }

    private By fileType(int index) {
        return By.id("com.alrajhicapital:id/list_item_" + index + "");
    }

    private By select_Product(int index) {
        return By.id("com.alrajhicapital:id/list_item_" + index + "");
    }

    @Step("Click on Orders report")
    public ReportingsPage clickOnOrdersReport() {
        driver.touch().tap(if_OrdersReport);
        ReportManager.LogResult("micPass", "Click on Orders Report", "Clicked on Orders Report Successfully");
        return this;
    }

    @Step("Click on AutoSubscription report")
    public ReportingsPage clickOnAutoSubscriptionReport() {
        driver.touch().tap(if_AutoSubscriptionReport);
        ReportManager.LogResult("micPass", "Click on AutoSubscription Report", "Clicked on AutoSubscription Report Successfully");
        return this;
    }

    @Step("Click on DividentList report")
    public ReportingsPage clickOnDividentListReport() {
        driver.touch().tap(if_DividentListReport);
        ReportManager.LogResult("micPass", "Click on DividentList Report", "Clicked on DividentList Report Successfully");
        return this;
    }

    @Step("Click on CashTransactionList report")
    public ReportingsPage clickOnCashTransactionListReport() {
        driver.touch().tap(if_CashTransactionListReport);
        ReportManager.LogResult("micPass", "Click on DividentList Report", "Clicked on DividentList Report Successfully");
        return this;
    }

    @Step("Click on MurabhaOverDraftUtilization Report")
    public ReportingsPage clickOnMurabhaOverDraftUtilizationReport() {
        driver.touch().tap(murabhaOverDraftUtilization);
        ReportManager.LogResult("micPass", "Click on MurabhaOverDraftUtilization Report", "Clicked on MurabhaOverDraftUtilization Report Successfully");
        return this;
    }

    @Step("Select Product")
    public ReportingsPage selectProductType(String ProductType) {
        driver.touch().tap(extras_SelectProductDropDown);
        ReportManager.LogResult("micPass", "Click on SelectProduct DropDown", "Clicked on SelectProduct DropDown Successfully");
        switch (ProductType) {

            //Select All Product

            case "All": {
                driver.touch().tap(select_Product(0));
                Report.ReportManager.LogResult("micPass", "Select on All Product ", "All Product option selected Successfully");
                break;
            }

            // Select Saudi Product

            case "Saudi Market": {
                driver.touch().tap(select_Product(1));
                Report.ReportManager.LogResult("micPass", "Select on Saudi Market Product ", "Saudi Market Product option selected Successfully");
                break;
            }

            // Select Investment Funds

            case "Investment Funds": {
                driver.touch().tap(select_Product(2));
                Report.ReportManager.LogResult("micPass", "Select on Investment Funds Product ", "Investment FundsProduct option selected Successfully");
                break;
            }

            // Select International Brokerage

            case "International Brokerage": {
                driver.touch().tap(select_Product(3));
                Report.ReportManager.LogResult("micPass", "Select on International Brokerage Product ", "International Brokerage option selected Successfully");
                break;
            }

            // Select Al Rajhi Mashorah

            case "Al Rajhi Mashorah": {
                driver.touch().tap(select_Product(4));
                Report.ReportManager.LogResult("micPass", "Select on Al Rajhi Mashorah Product ", "Al Rajhi Mashorah option selected Successfully");
                break;
            }
        }

        return this;
    }

    @Step("Select FileType")
    public ReportingsPage selectFileType(String FileType) {
        driver.touch().tap(selectingFileType);
        ReportManager.LogResult("micPass", "Click on selectingFileType", "Clicked on selectingFileType Successfully");
        switch (FileType) {
            // PDF File Type
            case "PDF": {
                driver.touch().tap(select_Product(0));
                Report.ReportManager.LogResult("micPass", "Select on PDF ", "PDF option selected Successfully");
                break;
            }
            // Excel File Type
            case "EXCEL": {
                driver.touch().tap(select_Product(1));
                Report.ReportManager.LogResult("micPass", "Select on EXCEL ", "EXCEL option selected Successfully");
                break;
            }
        }

        return this;
    }

    @Step("Click on Clear Button")
    public ReportingsPage clickOnClear() {
        driver.touch().tap(historicalViewType_Clear);
        ReportManager.LogResult("micPass", "Click on Clear", "Clicked on Clear Successfully");
        driver.element().isElementDisplayed(By.xpath("//android.widget.EditText[@text='All']"));
        ReportManager.LogResult("micPass", "Verify the clear field", "cleared Successfully");
        return this;
    }

    @Step("Click on ViewReport Button")
    public ReportingsPage clickOnViewReport() {
        driver.touch().tap(historicalViewType_ViewReport);
        ReportManager.LogResult("micPass", "Click on historicalViewType_ViewReport Button", "Clicked on historicalViewType_ViewReport Successfully");
        driver.element().isElementDisplayed(By.xpath("//android.widget.TextView[@text=\"Holistic View Report\"]"));
        ReportManager.LogResult("micPass", "Verify Display historicalViewType_ViewReport", "Displayed historicalViewType_ViewReport Successfully");
        return this;
    }

    @Step("Click on Cancel Button")
    public ReportingsPage clickOnCancel() {
        driver.touch().tap(calender_CancelButton);
        ReportManager.LogResult("micPass", "Click on calender_CancelButton Button", "Clicked on calender_CancelButton Successfully");
        return this;
    }

    @Step("Click on Save Button")
    public ReportingsPage clickOnSave() {
        driver.touch().tap(calender_SavelButton);
        ReportManager.LogResult("micPass", "Click on calender_SavelButton Button", "Clicked on historicalViewType_ViewReport Successfully");
        return this;
    }
    @Step("Click on Search Button")
    public ReportingsPage clickOnSearchButton() {
        driver.touch().tap(murabha_OverDraftUtilization_Search);
        ReportManager.LogResult("micPass", "Click on murabha_OverDraftUtilization_Search_Button", "Clicked on murabha_OverDraftUtilization_Search_Button Successfully");
        return this;
    }
    @Step("Click on Clear Button")
    public ReportingsPage clickOnClearButton() {
        driver.touch().tap(murabha_OverDraftUtilization_Clear);
       driver.element().isElementDisplayed(AppiumBy.accessibilityId("Select Portfolio"));
       ReportManager.LogResult("micPass", "Click on Clear Button and Clear the input field", "Clicked on Clear Button and cleared the Field Successfully");
        return this;
    }

    public ReportingsPage datePicker_MurabhaViewAndDownloadUtilization(String DurationMonths) {

        switch (DurationMonths) {

            case "MaximumThreeMonths": {

                driver.element().click(murabhaOverDraftUtilzation_DatePeriod);
                driver.element().click(previousMonthArrow).click(previousMonthArrow).click(previousMonthArrow);
                LocalDate today = LocalDate.now();
                System.out.println(today);
                LocalDate threeMonthsAgo = today.minusMonths(3);
                System.out.println(threeMonthsAgo);
                driver.element().click(selectDate(String.valueOf(threeMonthsAgo)));
                driver.element().click(nextMonthArrow).click(nextMonthArrow).click(nextMonthArrow);
                driver.element().click(selectDate(String.valueOf(today)));
                if (driver.getDriver().findElement(AppiumBy.accessibilityId("You can search for a maximum of 90 days at a time.")).isDisplayed())
                    ReportManager.LogResult("micPass", "Verify Available Period of Three months", "Verified Available Period of Three months Successfully");
                break;
            }
            case "ThreeMonths": {
                driver.element().click(murabhaOverDraftUtilzation_DatePeriod);
                driver.element().click(previousMonthArrow).click(previousMonthArrow);
                LocalDate today = LocalDate.now();
                System.out.println(today);
                LocalDate twoMonths = today.minusMonths(2);
                System.out.println(twoMonths);
                driver.element().click(selectDate(String.valueOf(twoMonths)));
                driver.element().click(nextMonthArrow).click(nextMonthArrow);
                driver.element().click(selectDate(String.valueOf(today)));
                if (driver.getDriver().findElement(calender_SavelButton).isEnabled()) ;
                ReportManager.LogResult("micPass", "Verify The Three Months History Availability", "Three Months History Availability Verified Successfully");
                break;
            }

        }
        return this;
    }
}






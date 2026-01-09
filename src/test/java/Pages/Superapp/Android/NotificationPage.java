package Pages.Superapp.Android;

import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class NotificationPage {

    ////// constructor //////
    SHAFT.GUI.WebDriver driver;
    public NotificationPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    ////// locators //////
    private final By allTab = By.id("com.alrajhicapital:id/pills_picker_0");
    private final By localTab = By.id("com.alrajhicapital:id/pills_picker_1");
    private final By internalTab = By.id("com.alrajhicapital:id/pills_picker_2");
    private final By othersTab = By.id("com.alrajhicapital:id/pills_picker_3");
    private final By filterIcon = By.id("com.alrajhicapital:id/search_right_icon_0");
    private final By filterTypeDropDown = By.id("com.alrajhicapital:id/notification_type");
    private final By filterFromDate = By.id("com.alrajhicapital:id/notification_type_from");
    private final By filterToDate = By.id("com.alrajhicapital:id/notification_type_to");
    private final By clearFilerBtn = By.id("com.alrajhicapital:id/notification_type_clear");
    private final By filterBtn = By.id("com.alrajhicapital:id/notification_type_filter");


    ///////////  Actions /////////

    @Step("validate on notification tabs")
    public NotificationPage verifyTabs(){
        driver.verifyThat().element(allTab).exists().perform();
        driver.verifyThat().element(localTab).exists().perform();
        driver.verifyThat().element(internalTab).exists().perform();
        driver.verifyThat().element(othersTab).exists().perform();
        ReportManager.LogResult("micPass","verify notification tabs","tabs verified Successfully");
        BaseTest.executionStatus="Success";
        return this;
    }
    @Step("validate on filter options")
    public NotificationPage verifyFilterOptions(){
        driver.verifyThat().element(filterTypeDropDown).exists().perform();
        driver.verifyThat().element(filterFromDate).exists().perform();
        driver.verifyThat().element(filterToDate).exists().perform();
        driver.verifyThat().element(clearFilerBtn).exists().perform();
        driver.verifyThat().element(filterBtn).exists().perform();
        ReportManager.LogResult("micPass","verify notification tabs","tabs verified Successfully");
        BaseTest.executionStatus="Success";
        return this;
    }

    @Step("click on filter icon")
    public NotificationPage clickOnFilterIcon(){
        driver.touch().tap(filterIcon);
        ReportManager.LogResult("micPass","click on filter icon","filter icon clicked Successfully");
        BaseTest.executionStatus="Success";
        return this;
    }

    @Step("click on clear filter btn")
    public NotificationPage clickOnClearFilterBtn(){
        driver.touch().tap(clearFilerBtn);
        ReportManager.LogResult("micPass","click on clear filter btn","clear filter btn clicked Successfully");
        BaseTest.executionStatus="Success";
        return this;
    }


}

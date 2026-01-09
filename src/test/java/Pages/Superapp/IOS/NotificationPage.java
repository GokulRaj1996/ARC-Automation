package Pages.Superapp.IOS;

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
    private final By allTab = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_0");
    private final By localTab = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_1");
    private final By internalTab = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_2");
    private final By othersTab = AppiumBy.accessibilityId("com.alrajhicapital:id/pills_picker_3");
    private final By filterIcon = AppiumBy.accessibilityId("com.alrajhicapital:id/app_bar_right_icon_0");
    private final By filterTypeDropDown = AppiumBy.accessibilityId("com.alrajhicapital:id/notification_type");
    private final By filterFromDate = AppiumBy.accessibilityId("com.alrajhicapital:id/notification_type_from");
    private final By filterToDate = AppiumBy.accessibilityId("com.alrajhicapital:id/notification_type_to");
    private final By clearFilerBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/notification_type_clear");
    private final By filterBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/notification_type_filter");


    ///////////  Actions /////////

    @Step("validate on notification tabs")
    public NotificationPage verifyTabs(){
        driver.verifyThat().element(allTab).exists().perform();
        driver.verifyThat().element(localTab).exists().perform();
        driver.verifyThat().element(internalTab).exists().perform();
        driver.verifyThat().element(othersTab).exists().perform();
        ReportManager.LogResult("micPass","verify notification tabs","tabs verified Successfully");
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
        return this;
    }

    @Step("click on filter icon")
    public NotificationPage clickOnFilterIcon(){
        driver.touch().tap(filterIcon);
        ReportManager.LogResult("micPass","click on filter icon","filter icon clicked Successfully");
        return this;
    }

    @Step("click on clear filter btn")
    public NotificationPage clickOnClearFilterBtn(){
        driver.touch().tap(clearFilerBtn);
        ReportManager.LogResult("micPass","click on clear filter btn","clear filter btn clicked Successfully");
        return this;
    }


}

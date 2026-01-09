package Pages.Superapp.Android;

import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class InviteFriendsPage {

    ////// constructor //////
    SHAFT.GUI.WebDriver driver;
    public InviteFriendsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    ////// locators //////
    private final By shareButton = AppiumBy.accessibilityId("com.alrajhicapital:id/share");
    private final By whatsBtn = AppiumBy.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/pressable_item\"])[1]");
    private final By whatsBtnIOS = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/pressable_item\"])[1]");
    private final By snapBtn = AppiumBy.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/pressable_item\"])[2]");
    private final By snapBtnIOS = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/pressable_item\"])[2]");
    private final By instaBtn = AppiumBy.xpath("(//android.view.ViewGroup[@content-desc=\"com.alrajhicapital:id/pressable_item\"])[3]");
    private final By instaBtnIOS = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/pressable_item\"])[3]");
    private final By shareBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/share");


    ///////////  Actions /////////

    @Step("click on share button")
    public InviteFriendsPage clickOnShareBtn(){
        driver.touch().tap(shareButton);
        ReportManager.LogResult("micPass","click on share button","share button clicked Successfully");
        BaseTest.executionStatus="Success";
        ReportManager.captureScreenShotMobAndriod(driver,new Throwable().getStackTrace() [0].getMethodName());
        return this;
    }
    @Step("click on whats button")
    public InviteFriendsPage validateOnSocialBtns(){
        driver.element().verifyThat(shareBtn).exists().perform();
        if(BaseTest.device.equalsIgnoreCase("android")){
            driver.touch().tap(whatsBtn);

        }
        else{
            driver.touch().tap(whatsBtnIOS);
        }
        ReportManager.LogResult("micPass","click on Whatsapp button","Whatsapp button clicked Successfully");
        BaseTest.executionStatus="Success";
        return this;
    }

}

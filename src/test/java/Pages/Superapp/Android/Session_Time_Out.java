package Pages.Superapp.Android;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class Session_Time_Out {


    SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public Session_Time_Out(SHAFT.GUI.WebDriver driver) {

        this.driver = driver;
    }


    ////// locators //////
    private final By sessionTimeout = By.xpath("//android.widget.TextView[@text=\"Session Time Out\"]");
    private final By Timeout_15 = By.xpath("//android.widget.TextView[@text='15 Minutes']");
    private final By Timeout_30 = By.xpath("//android.widget.TextView[@text=\"30 Minutes\"]");
    private final By Timeout_45 = By.xpath("//android.widget.TextView[@text=\"45 Minutes\"]");
    private final By Timeout_60 = By.xpath("//android.widget.TextView[@text=\"60 Minutes\"]");
    private final By Timeout_save = By.id("com.alrajhicapital:id/session_timeout_save_button");


    @Step("Scroll_to_session_TimeOut")
    public Session_Time_Out Scroll_to_session_TimeOut() throws InterruptedException {
        xyCoordinates();
        ReportManager.LogResult("micPass", "scroll to sessionTimeout", "Scroll successfully");

        return this;
    }

    public Session_Time_Out xyCoordinates() throws InterruptedException {
        TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());

        int startX1 = 523;
        int startY1 = 1900;
        int endX1 = 200;
        int endY1 = 10;
        touchAction.longPress(PointOption.point(startX1, startY1))
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();
        Thread.sleep(2000);
        int startX2=523;
        int startY2=1900;
        int endX2=500;
        int endY2=20;
        touchAction.longPress(PointOption.point(startX2, startY2))
                .moveTo(PointOption.point(endX2, endY2))
                .release()
                .perform();


        return this;
    }
    @Step("Click on SessionTimeOut")
    public Session_Time_Out clickonSessionTimeOut() throws InterruptedException {
        driver.element().click(sessionTimeout);
        ReportManager.LogResult("micPass", "Click on Personal_Info", "Personal_info_Page_should_display");

        return this;
    }
    @Step("Select 15 Minutes Timeout")
    public Session_Time_Out TimeOut_15mins() throws InterruptedException {
        Thread.sleep(2000);
        driver.touch().tap(Timeout_15);
        ReportManager.LogResult("micPass", "select 15 mins", "Timeout selected successfully");

        return this;
    }

    @Step("Select 15 Minutes Timeout")
    public Session_Time_Out TimeOut_60mins() throws InterruptedException {
        Thread.sleep(2000);
        driver.touch().tap(Timeout_60);
        BaseTest.executionStatus="Success";
        ReportManager.LogResult("micPass", "select 15 mins", "Timeout selected successfully");

        return this;
    }
    @Step("Select 15 Minutes Timeout")
    public Session_Time_Out save_Timeout() throws InterruptedException {
        driver.element().click(Timeout_save);
        BaseTest.executionStatus="Success";
        ReportManager.LogResult("micPass", "Click on save", "selected Timeout should be selected");

        return this;
    }

}

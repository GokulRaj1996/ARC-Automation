package Pages.Superapp.Android;

import Report.ReportManager;
import com.shaft.driver.SHAFT;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class ManageAutoSubscriptionPage {
    private SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;


    private static int activePlanCounter = Integer.parseInt(System.getProperty("activeSubPlan"));
    public ManageAutoSubscriptionPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    ////////// Locators /////////
    private final By manageAutoTxt = By.xpath("//android.widget.TextView[@text=\"Manage Auto-Subscription\"]");
    private final By firstAutoPlan = By.xpath("(//android.widget.TextView[@text=\"ACTIVE\"])[1]");
    private By autoSubPlan(){
        return By.xpath("(//android.widget.TextView[@text=\"ACTIVE\"])[" + (activePlanCounter+1) + "]");
    }
    private final By saveBtn = By.xpath("//android.view.ViewGroup[@content-desc=\"Save\"]");
    private final By cancelBtn = By.xpath("//android.view.ViewGroup[@content-desc=\"Cancel Auto-Subscription\"]");
    private final By confirmCancelBtn = By.xpath("//android.widget.TextView[@text=\"Confirm\"]");
    private final By sucessUpdateTxt = By.xpath("//android.widget.TextView[@text=\"Your Auto subscribe order has been successfully updated\"]");
    private final By sucessCancelTxt = By.xpath("//android.widget.TextView[@text=\"Your auto-subscription plan has been canceled.\"]");
    private final By doneBtn = By.xpath("//android.view.ViewGroup[@content-desc=\"Done\"]");

    ////// plan fields are not unique so the locator will not work for different plans

    ////////// Actions //////////


    @Step("Validate on Manage Auto Subscription Page")
    public ManageAutoSubscriptionPage validateOnManageAutoPage(){
        ReportManager = new ReportManager(driver);

        driver.verifyThat().element(manageAutoTxt).exists().perform();
        ReportManager.LogResult("micPass","Verify  on manage Auto Txt","manage Auto Txt exist");

        return this;
    }
    @Step("Validate on success screen for update Auto Subscription plan")
    public ManageAutoSubscriptionPage validateOnUpdateAutoPlan(){
        driver.verifyThat().element(sucessUpdateTxt).exists().perform();
        ReportManager.LogResult("micPass","Verify  on sucess Update Txt","sucess Update Txt exist");

        return this;
    }
    @Step("Validate on success screen for cancel Auto Subscription plan")
    public ManageAutoSubscriptionPage validateOnCancelAutoPlan(){
        driver.verifyThat().element(sucessCancelTxt).exists().perform();
        ReportManager.LogResult("micPass","Verify  on sucess cancel Txt","sucess cancel Txt exist");

        return this;
    }
    @Step("Click on active auto subscription plan")
    public ManageAutoSubscriptionPage clickOnActivePlan(){
        driver.touch().tap(autoSubPlan());
        ReportManager.LogResult("micPass","Tap on auto Sub Plan","auto Sub Plan Clicked Sucessfully");


        return this;
    }
    @Step("Click on save auto subscription plan")
    public ManageAutoSubscriptionPage clickOnSavePlan(){
        driver.touch().tap(saveBtn);
        ReportManager.LogResult("micPass","Tap on save Btn","save Btn Clicked Sucessfully");

        return this;
    }
    @Step("Click on confirm Cancel auto subscription plan")
    public ManageAutoSubscriptionPage clickOnConfirmCancelAutoSubPlan(){
        driver.touch().tap(confirmCancelBtn);
        ReportManager.LogResult("micPass","Tap on confirm Cancel Btn","confirm Cancel Btn Clicked Sucessfully");

        return this;
    }
    @Step("Click on cancel auto subscription plan")
    public ManageAutoSubscriptionPage clickOnCancelPlan(){
        driver.touch().tap(cancelBtn);
        ReportManager.LogResult("micPass","Tap on Cancel Btn","Cancel Btn Clicked Sucessfully");

        activePlanCounter++;
        System.setProperty("activeSubPlan", String.valueOf(activePlanCounter));
        return this;
    }
}

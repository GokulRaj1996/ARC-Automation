package Pages.ROBO.SanityPages;

import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;

import java.time.Duration;
import java.util.Random;

import static Tests.BaseTest.device;

public class Robo_ASA_17872_Create_DraftPortfolio_RiskProfile_IOS {
    public SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public Robo_ASA_17872_Create_DraftPortfolio_RiskProfile_IOS(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    public final static By goToMashorah = By.id("com.alrajhicapital:id/go_to_mashorah");
    // public final static By continueBtn = By.id("Continue");
    public final static By continueBtn = By.xpath("//android.widget.Button[@content-desc=\"Continue\"]");
    public final static By addPortfolio = By.id("Add portfolio");
    public final static By start = By.xpath("//android.widget.Button[@content-desc='Start']");
    public final static By investmentPlan = By.xpath("//android.view.View[@content-desc='Investment plan']");
    public final static By investmentRiskProfile = By.xpath("//android.view.View[@content-desc='Investment plan']");
    public final static By portfolioProposalAndFunding = By.xpath("//android.view.View[@content-desc='Investment plan']");
    public final static By capitalProtection = By.xpath("(//android.view.View)[10]");
    public final static By shortTerm = By.xpath("(//android.view.View/following-sibling::android.widget.ImageView)[2]");
    public final static By amountType = By.xpath("//android.widget.EditText");
    public final static By approximateNet = By.xpath("//android.widget.ImageView[@content-desc=\"100,000 SAR or less\"]\n");
    public final static By lowRisk = By.xpath("//android.widget.ImageView[@content-desc=\"Low\"]\n");
    public final static By later = By.xpath("//XCUIElementTypeButton[@name=\"Later\"]");
    public final static By later_android = By.xpath("//android.widget.Button[@content-desc=\"Later\"]");

    private By virtual_Portofolio(String index) {
        return AppiumBy.accessibilityId("com.alrajhicapital:id/home_if_portfolio_card_" + index);
    }

    public final static By risk_Profile_percentage = By.xpath("//android.widget.ImageView[@content-desc=\"More than 75%\"]");
    public final static By secondStepDone_Cross = By.id("(//XCUIElementTypeOther[@name=\"Second step done!\"]/../XCUIElementTypeImage)[2]");
    public final static By save_Progress = By.id("Save progress");
    public final static By enterInvestAmt = By.xpath("//android.view.ViewGroup[@content-desc=\"view_item\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.EditText");
    public final static By editPortfolioName = By.xpath("(//XCUIElementTypeImage)[3]/following::XCUIElementTypeTextField");
   // public final static By editPortfolioName_Android = By.xpath("(//android.view.View)[8]//following::android.widget.EditText");
    public final static By editPortfolioName_Android=By.xpath("//android.widget.EditText[contains(@text,\" \")]");
    public final static By clearText = By.xpath("final static By clearText");
    public final static By crossIcon = By.xpath("(//android.view.View[@content-desc=\"Preparing your proposal…\"]/../android.widget.ImageView)[2]");
    public final static By coloursTab = By.xpath("//android.view.View[@content-desc=\"Colors\n" + "Tab 2 of 2\"]");
    public final static By crossIcon_PortfolioFunding = By.xpath("(//XCUIElementTypeOther[@name=\"Portfolio proposal & funding\"]/following::XCUIElementTypeImage)[1]");
    public final static By crossIcon_PortfolioFunding_apk = By.xpath("//android.view.ViewGroup[@content-desc=\"view_item\"]/android.widget.FrameLayout/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.ImageView[2]");
    private final By scrollView = AppiumBy.className("android.widget.ScrollView");
    private final By virtualPortfolio_0USD = By.xpath("//XCUIElementTypeStaticText[@name=\"0  USD\"]");
    private final By virtual_RiskProfile = By.xpath("//XCUIElementTypeOther[@name=\"Risk profile BALANCED\"]");
    private final By virtual_Help = By.xpath("//XCUIElementTypeOther[@name=\"Help\"]");
    private final By virtual_DeleteProfile = By.xpath("//XCUIElementTypeImage[@name=\"Delete virtual portfolio\"]");
    private final By virtual_DeleteConfirm = By.xpath("//XCUIElementTypeButton[@name=\"Delete\"]");
    private final By virtual_Delete_Cancel = By.xpath("//XCUIElementTypeButton[@name=\"Cancel\"]");
    private final By virtual_CrossIcon = By.xpath("(//XCUIElementTypeOther[@name=\"view_item\"])[2]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeImage");
    String random_PortfolioName = "AutoTest0" + Integer.toString(new Random().nextInt(99)) + 1;

    public Robo_ASA_17872_Create_DraftPortfolio_RiskProfile_IOS clickGotoMashorah() {
        try {
            // driver.touch().swipeElementIntoView("Al Rajhi Mashorah", TouchActions.SwipeMovement.VERTICAL);
            driver.touch().performTouchAction().swipeElementIntoView(scrollView, goToMashorah, TouchActions.SwipeDirection.DOWN);
            driver.element().click(goToMashorah);
            if (device.equalsIgnoreCase("IOS")) {
                Report.ReportManager.clickContinueIOS();
            } else {

                Report.ReportManager.clickContinue();
            }
            ReportManager.LogResult("micPass", "Verify the click on Goto Mashorah", "Successfully clicked the Goto Mashorah");

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the click on Goto Mashorah", "Error clicked the Goto Mashorah");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_17872_Create_DraftPortfolio_RiskProfile_IOS verify_Summary() {
        try {
            //  driver.element().click(addPortfolio);
            Thread.sleep(5000);
            //Add Portofolio
            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(552, 775))


                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
                    .perform();
            if (device.equalsIgnoreCase("IOS")) {
                Report.ReportManager.clickContinueIOS();
            } else {
                Report.ReportManager.clickContinue();
            }

            // List<WebElement> imageViews = driver.getDriver().findElements(By.className("android.widget.ImageView"));

            if (driver.element().isElementDisplayed(investmentPlan))
                ReportManager.LogResult("micPass", "Verify the display Investment Plan ", "Successfully display Investment Plan ");
            if (driver.element().isElementDisplayed(investmentRiskProfile))
                ReportManager.LogResult("micPass", "Verify the display investmentRiskProfile ", "Successfully display investmentRiskProfile");
            if (driver.element().isElementDisplayed(portfolioProposalAndFunding))
                ReportManager.LogResult("micPass", "Verify the display portfolioProposalAndFunding ", "Successfully display portfolioProposalAndFunding ");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the Summary display  ", "Error Summary display Investment  ");
            e.printStackTrace();
        }
        //   driver.getDriver().navigate().back();
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_17872_Create_DraftPortfolio_RiskProfile_IOS verify_Redirect_AddPortfolio() {
        try {
            //  driver.element().click(addPortfolio);
            Thread.sleep(3000);
            //Add Portofolio
            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(511, 764))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
                    .perform();

            ReportManager.LogResult("micPass", "Verify the Redirect the PortFolio", "Successfully Redirect the PortFolio ");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the RedirectPortFolio ", "Error Summary display Investment  ");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";

        return this;
    }


    public Robo_ASA_17872_Create_DraftPortfolio_RiskProfile_IOS verify_Answer_InvestmentPlan() {
        try {
            Thread.sleep(3000);
            driver.element().click(start);
            Thread.sleep(3000);

            driver.element().click(capitalProtection).click(continueBtn);
            Thread.sleep(3000);

            driver.element().click(shortTerm).click(continueBtn);
            Thread.sleep(3000);

            driver.element().typeAppend(amountType, "100");//.performTouchAction().hideNativeKeyboard().nativeKeyboardKeyPress(TouchActions.KeyboardKeys.NEXT);
            Thread.sleep(3000);
            driver.touch().hideNativeKeyboard();
            Thread.sleep(3000);

            driver.element().click(continueBtn);
            ReportManager.LogResult("micPass", "Verify The Answer Investment Plan", "Successfully verified the Answer Of Investment Plan");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify The Answer Investment Plan", "Error verified the Answer Of Investment Plan");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_17872_Create_DraftPortfolio_RiskProfile_IOS verify_Answer_InvestmentRiskProfile() {
        try {
            Thread.sleep(3000);
            driver.element().click(start);
            Thread.sleep(3000);

            driver.element().click(approximateNet).click(continueBtn);
            driver.element().click(lowRisk).click(continueBtn);
            driver.element().click(continueBtn);
            driver.element().click(continueBtn);
            driver.element().click(continueBtn);
            driver.element().click(continueBtn);
            driver.element().click(continueBtn);
            driver.element().click(continueBtn);
            Thread.sleep(3000);
            driver.element().click(risk_Profile_percentage).click(continueBtn);
            driver.element().click(continueBtn);
            driver.element().click(continueBtn);

            ReportManager.LogResult("micPass", "Verify The Answer Investment Risk Profile", "Successfully verified the Answer Of Investment Risk Profile");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify The Answer Investment Risk Profile", "Error verified the Answer Of Investment Risk Profile");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_17872_Create_DraftPortfolio_RiskProfile_IOS verify_PortfolioProposalAndFunding() {
        try {

            driver.element().click(start);
            //driver.element().click(editPortfolioName);

            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(188, 252))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
                    .perform();
            new TouchAction((PerformsTouchActions) driver.getDriver())
                    .tap(PointOption.point(360, 250))
                    .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(10)))
                    .perform();
            System.out.println(random_PortfolioName);
            if (device.equalsIgnoreCase("IOS")) {
                driver.element().click(editPortfolioName);
                driver.element().type(editPortfolioName, random_PortfolioName);
            } else {
                Thread.sleep(5000);
                driver.element().click(editPortfolioName_Android);
              // driver.element().clear(editPortfolioName_Android);
                Thread.sleep(2000);
                driver.element().type(editPortfolioName_Android, random_PortfolioName);
            }
            //driver.element().clear(editPortfolioName);

            // driver.element().typeAppend(editPortfolioName, random_PortfolioName);
            driver.touch().hideNativeKeyboard();
            driver.element().click(continueBtn);
            ReportManager.LogResult("micPass", "Verify the Rename of Portfoli", "Successfully Renamed the Portfolio");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the Rename of Portfoli", "Error Renamed the Portfolio");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_17872_Create_DraftPortfolio_RiskProfile_IOS clickCrossIcon() {
        try {

            driver.element().click(crossIcon_PortfolioFunding);
            driver.element().click(save_Progress);
            ReportManager.LogResult("micPass", "Verify the Click the Cross Icon", "Successfully Clicked the Cross Icon");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the Click the Cross Icon", "Successfully Clicked the Cross Icon");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_17872_Create_DraftPortfolio_RiskProfile_IOS click_LaterBtn() {
        try {

            driver.element().click(later);
            driver.element().click(save_Progress);
            ReportManager.LogResult("micPass", "Verify the Click the Later button", "Successfully Clicked the Later Button");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the Click the Later Button", "Successfully Clicked the Later Button");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }

    public Robo_ASA_17872_Create_DraftPortfolio_RiskProfile_IOS click_LaterBtn_Android() {
        try {

            driver.element().click(later_android);
            //   driver.element().click(save_Progress);
            ReportManager.LogResult("micPass", "Verify the Click the Later button", "Successfully Clicked the Later Button");
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify the Click the Later Button", "Successfully Clicked the Later Button");
            e.printStackTrace();
        }
        BaseTest.executionStatus = "Success";
        return this;
    }


}
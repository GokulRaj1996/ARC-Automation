package Pages.Superapp.Android;

import Helper.OtpReader;
import Helper.utils;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;

import javax.mail.MessagingException;
import java.io.IOException;


public class LocalBrokrageFinancingPage {

    SHAFT.GUI.WebDriver driver;

    public LocalBrokrageFinancingPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    ////////// locators //////////


    private final By continueSplashBtn = By.id("com.alrajhicapital:id/lms_intro_continue_button");
    private final By applyBtn = By.id("com.alrajhicapital:id/lms_select_product_apply_button");
    private final By continueBtn = By.id("com.alrajhicapital:id/lms_intro_continue_button");
    // private final By continueSuitabilityBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    private final By Firstcontinue = By.id("com.alrajhicapital:id/lms_suitability_step_edit_continue_button");
    private final By continueSuitabilityBtn = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
    private final By stocksCard = By.id("com.alrajhicapital:id/lms_collaterals_stocks_card_press");
    private final By firstStockRow = By.id("com.alrajhicapital:id/lms_collaterals_single_stock_row_container_0");
    private final By collateralsContinueBtn = By.id("com.alrajhicapital:id/lms_collaterals_continue_button");
    private final By collateralsContinueBtnIOS = By.id("com.alrajhicapital:id/lms_collaterals_continue_button");
    private final By amountRequested = AppiumBy.id("com.alrajhicapital:id/lms_amount_requested_amount_requested_input");
    private final By confirmAmountRequestedBtn = By.id("com.alrajhicapital:id/lms_amount_requested_confirm_button");
    private final By createNewMurabahaPortfolioBtn = AppiumBy.id("com.alrajhicapital:id/create_murabaha_portfolio_button");
    private final By productsScrollView = By.id("com.alrajhicapital:id/lms_select_product_products_container");
    //    private final By overDraftProduct = AppiumBy.xpath("(//android.widget.TextView[@text=\"Murabaha Product Overdraft\"])[1]");
    private final By overDraftProduct = By.id("com.alrajhicapital:id/lms_murabaha_product_container_0");
    private final By summaryScrollView = AppiumBy.className("android.widget.ScrollView");
    private final By declarationCheckBox = By.id("com.alrajhicapital:id/lms_summary_declaration_check");
    private final By simahCheckBox = By.id("com.alrajhicapital:id/lms_summary_simah_check");
    private final By termsCheckBox = By.id("com.alrajhicapital:id/lms_summary_terms_check");
    private final By riskCheckBox = By.id("com.alrajhicapital:id/lms_summary_risks_check");
    private final By summaryConfirmApplyBtn = By.id("com.alrajhicapital:id/lms_summary_confirm_apply_button");
    private final By test = By.id("com.alrajhicapital:id/lms_amount_requested_amount_requested_input");
    private final By doneKeyBoardBtn = AppiumBy.accessibilityId("Done");
    private final By collateralCashCard = By.id("com.alrajhicapital:id/lms_collaterals_cash_card_press");
    private final By collateralCashInput = By.id("com.alrajhicapital:id/lms_collaterals_cash_input");
    private final By trackYourApplicationBtn = By.id("com.alrajhicapital:id/feedback_secondary_button_two");
    private final By product_Apply_Btn = By.id("com.alrajhicapital:id/lms_select_product_apply_button");
    private final By colletral_Select_Portfolio = By.id("com.alrajhicapital:id/lms_collaterals_portfolio_select");
    private final By selectPortfollio = By.id("com.alrajhicapital:id/-");
    private final By clearBtn = AppiumBy.xpath("(//XCUIElementTypeStaticText[@name=\"com.alrajhicapital:id/c\"])[2]");
    private final By portfolioSelect = By.id("com.alrajhicapital:id/lms_collaterals_portfolio_select");
    private final By bCPortfolio_Product = AppiumBy.accessibilityId("Bc");
    private final By automationPF109 = AppiumBy.accessibilityId("AutomationPF109");
    private final By automationPF946 = AppiumBy.accessibilityId("AutomationPF946");
    private final By requestNumber_TrackApplication = By.xpath("(//android.widget.TextView[@text=\"Request Number\"])[1]");
    private final By amountRequested_TrackApplication = By.xpath("(//android.widget.TextView[@text=\"Amount requested\"])[1]");
    private final By applicationStatus_trackApplication = By.xpath("(//android.widget.TextView[contains(@text,\"Application\")])[2]");
    private final By trackMyApplications = By.id("com.alrajhicapital:id/lms_track_my_application");

    private final By applyLocalBrokerageFinance = By.xpath("//android.widget.TextView[@text=\"Apply for Local Brokerage Financing\"]");
    private final By confirm_Cancel_MurabhaApplication = By.id("com.alrajhicapital:id/feedback_sheet_first_button_column");

    public By trackApplications(String index) {
        return By.id("com.alrajhicapital:id/lms_track_applications_application_item_" + index);
    }

    public final By firstPortfolio = By.xpath("//android.widget.TextView[@text=\"AutomationPF54\"]");
    private final By cancel_TrackMyApplication = By.xpath("(//android.widget.TextView[@text='Cancel'])[1]");

    Report.ReportManager ReportManager;






    /////// Actions ///////

    @Step("Select Overdraft product")
    public LocalBrokrageFinancingPage selectOverdraftProduct() throws InterruptedException, MessagingException, IOException {
        // Thread.sleep(3000);
        utils.waitForElementToPresent(driver, continueBtn, 10);
        Report.ReportManager.LogResult("micPass", "Click on continueSplashBtn", "continue Splash Btn Clicked Successfully");
        // Thread.sleep(3000);
        utils.waitForElementToPresent(driver, applyBtn, 5);
        //driver.element().waitToBeReady(applyBtn);//
      //  driver.element().click(applyBtn);
        Report.ReportManager.LogResult("micPass", "Swipe on overDraftProduct", "overDraftProduct swiped Successfully");
        driver.touch().tap(continueSuitabilityBtn);
        Report.ReportManager.LogResult("micPass", "proceed suitability step", "suitability step proceeded Successfully");
        driver.touch().tap(collateralCashCard).tap(collateralCashInput).element().type(collateralCashInput, "5000").touch().hideNativeKeyboard();//nativeKeyboardKeyPress(TouchActions.KeyboardKeys.DONE);
        Report.ReportManager.LogResult("micPass", "enter collateral cash amount", "cash entered Successfully");
        driver.element().touch().tap(collateralsContinueBtn);
        Report.ReportManager.LogResult("micPass", "click on collateral continue btn", "continue btn clicked Successfully");
        driver.element().typeAppend(amountRequested, "1000").touch().hideNativeKeyboard().tap(confirmAmountRequestedBtn);
        Report.ReportManager.LogResult("micPass", "add amount request and click on confirm btn", "amount requested screen proceeded Successfully");
        //  Thread.sleep(2000);
        utils.waitForElementToPresent(driver, createNewMurabahaPortfolioBtn, 5);
        driver.element().click(createNewMurabahaPortfolioBtn);
        Report.ReportManager.LogResult("micPass", "Click on create new portfolio", "btn clicked Successfully");
        //driver.touch().performTouchAction().swipeElementIntoView(summaryScrollView,riskCheckBox, TouchActions.SwipeDirection.DOWN)
        TouchAction touchAction = new TouchAction((PerformsTouchActions) driver.getDriver());
        int startX1 = 523;
        int startY1 = 1900;
        int endX1 = 200;
        int endY1 = 10;
        touchAction.longPress(PointOption.point(startX1, startY1))
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();
        touchAction.longPress(PointOption.point(startX1, startY1))
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();
        touchAction.longPress(PointOption.point(startX1, startY1))
                .moveTo(PointOption.point(endX1, endY1))
                .release()
                .perform();
        driver.element().touch()
                .tap(declarationCheckBox)
                .tap(simahCheckBox)
                .tap(termsCheckBox)
                .tap(riskCheckBox)
                .tap(summaryConfirmApplyBtn);
        Report.ReportManager.LogResult("micPass", "check all terms boxes and click on apply btn", "term boxes and apply btn are clicked Successfully");
        //  Thread.sleep(20000);
        Actions actions = new Actions(driver.getDriver());
        actions.sendKeys(OtpReader.otpReader(driver, "NotUCM")).perform();
        //  Thread.sleep(2000);

        Report.ReportManager.LogResult("micPass", "enter valid otp", "otp entered Successfully");
        driver.verifyThat().element(trackYourApplicationBtn).exists().perform();
        Report.ReportManager.LogResult("micPass", "validate that track your application exists", "track your application validated successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }


    @Step("Select Overdraft product")
    public LocalBrokrageFinancingPage clickApplyButton_LMS() throws Exception {
        final By proceedNextStep = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
        //  driver.element().waitToBeReady(applyBtn);
        driver.element().click(continueBtn);
        driver.element().click(applyBtn);
        Boolean elementStatus = null;
        try {
             Thread.sleep(3000);
            utils.waitForElementToPresent(driver, proceedNextStep, 15);
            elementStatus = driver.getDriver().findElement(proceedNextStep).isDisplayed();
        } catch (Exception e) {
            elementStatus = false;
        }
        if (elementStatus) {
            driver.element().click(proceedNextStep);
            // .click(portfolioSelect).click(firstPortfolio)
            // .click(bCPortfolio_Product)
            utils.waitForElementToPresent(driver, collateralsContinueBtn, 15);
            driver.element().click(collateralsContinueBtn)
                    .typeAppend(test, "1000").touch().hideNativeKeyboard().tap(confirmAmountRequestedBtn);
            driver.element().touch().tap(createNewMurabahaPortfolioBtn);
            Report.ReportManager.LogResult("micPass", "Click on create new portfolio", "btn clicked Successfully");
            driver.element().touch().swipeElementIntoView("Declaration that all submitted information is correct", TouchActions.SwipeMovement.VERTICAL);
            driver.touch()
                    .tap(declarationCheckBox)
                    .tap(simahCheckBox);
            driver.element().touch().swipeElementIntoView("Dear Customer: The classification of the investment’s risks level in Platinum product, which you desire to subscribe in: is high: and Based on your Suitability Questionnaire, the Transaction does not suit your risk apatite level, and your investment objectives. Therefore, we conclude that, the Transaction is not suitable to you. If you have the desire to enter into the transaction, please accept the following:\n" +
                    "I, hereby, acknowledge that, I have reviewed my suitability report, as well as the transaction’s risks and details, and would like to execute the transaction.", TouchActions.SwipeMovement.VERTICAL);
            driver.touch().tap(termsCheckBox)
                    .tap(riskCheckBox)
                    .tap(summaryConfirmApplyBtn);
            Report.ReportManager.LogResult("micPass", "check all terms boxes and click on apply btn", "term boxes and apply btn are clicked Successfully");
            // Thread.sleep(20000);
            Actions actions = new Actions(driver.getDriver());
            actions.sendKeys(OtpReader.otpReader(driver, "NotUCM")).perform();
            //Thread.sleep(2000);
            utils.waitForElementToPresent(driver, trackMyApplications, 5);

            driver.verifyThat().element(trackYourApplicationBtn).exists().perform();
            driver.element().click(trackYourApplicationBtn);
            BaseTest.executionStatus = "Success";

        }
        return this;
    }

    @Step("Click On Apply")
    public LocalBrokrageFinancingPage clickOnApply() throws Exception {
        driver.element().touch().performTouchAction().swipeElementIntoView("Apply", TouchActions.SwipeMovement.VERTICAL);
        driver.element().click(applyBtn);
        ReportManager.LogResult("micPass", "Click on Apply Button", "Clicked on Apply Button Successfully");
        ReportManager.clickContinue();
        return this;
    }

    @Step("Click On Continue Button")
    public LocalBrokrageFinancingPage clickOnContinueButton() throws Exception {
        driver.element().touch().performTouchAction().swipeElementIntoView("Apply", TouchActions.SwipeMovement.VERTICAL);
        driver.element().click(collateralsContinueBtn);
        Report.ReportManager.LogResult("micPass", "click on collateral continue btn", "continue btn clicked Successfully");
        return this;
    }

    @Step("Click On TrackMyApplications Button")
    public LocalBrokrageFinancingPage clickOnTrackMyApplicationsButton() throws Exception {
        driver.element().touch().performTouchAction().swipeElementIntoView("Apply", TouchActions.SwipeMovement.VERTICAL);
        driver.element().click(trackMyApplications);
        Report.ReportManager.LogResult("micPass", "click on TrackMyApplicationsButton", "TrackMyApplicationsButton clicked Successfully");
        return this;
    }

    @Step("Verify View List Of All margin lending")
    public LocalBrokrageFinancingPage verify_ListOfAllMarginLendingApplication() {
        driver.element().isElementDisplayed(requestNumber_TrackApplication);
        Report.ReportManager.LogResult("micPass", "View RequestNumber", "Viewd RequestNumber Successfull");
        driver.element().isElementDisplayed(applicationStatus_trackApplication);
        Report.ReportManager.LogResult("micPass", "View applicationStatus_trackApplication", "Viewd applicationStatus_trackApplication Successfull");
        driver.element().isElementDisplayed(amountRequested_TrackApplication);
        Report.ReportManager.LogResult("micPass", "View amountRequested_TrackApplication", "Viewd amountRequested_TrackApplication Successfull");
        return this;
    }

    @Step("Verify_ApplyLocalBrokeargeFinance_Link_Displayed")
    public LocalBrokrageFinancingPage verify_ApplyLocalBrokeargeFinance_Link_Displayed() throws Exception {
        driver.element().isElementDisplayed(applyLocalBrokerageFinance);
        Report.ReportManager.LogResult("micPass", "Verify_ApplyLocalBrokeargeFinance_Link_Displayed", "Verify_ApplyLocalBrokeargeFinance_Link_Displayed Successfully");
        return this;
    }

    @Step("Select Collateral product")
    public LocalBrokrageFinancingPage clickApplyButton_Collaterals() throws Exception {
        final By proceedNextStep = By.id("com.alrajhicapital:id/feedback_sheet_first_button_row");
        //  driver.element().waitToBeReady(applyBtn);
        driver.element().click(continueBtn);
        utils.MoveToByCoordinates(driver, 966, 1273, 130, 1216);
        driver.element().click(applyBtn);
        Boolean elementStatus = null;
        try {
            // Thread.sleep(3000);

            utils.waitForElementToPresent(driver, proceedNextStep, 15);
            elementStatus = driver.getDriver().findElement(proceedNextStep).isDisplayed();
        } catch (Exception e) {
            elementStatus = false;
        }
        if (elementStatus) {
            driver.element().click(proceedNextStep);
            // .click(portfolioSelect).click(firstPortfolio)
            // .click(bCPortfolio_Product)
            utils.waitForElementToPresent(driver, collateralsContinueBtn, 15);
            driver.element().click(collateralsContinueBtn)
                    .typeAppend(test, "1000").touch().hideNativeKeyboard().tap(confirmAmountRequestedBtn);
            driver.element().touch().tap(createNewMurabahaPortfolioBtn);
            Report.ReportManager.LogResult("micPass", "Click on create new portfolio", "btn clicked Successfully");
            driver.element().touch().swipeElementIntoView("Declaration that all submitted information is correct", TouchActions.SwipeMovement.VERTICAL);
            driver.touch()
                    .tap(declarationCheckBox)
                    .tap(simahCheckBox);
            driver.element().touch().swipeElementIntoView("Dear Customer: The classification of the investment’s risks level in Platinum product, which you desire to subscribe in: is high: and Based on your Suitability Questionnaire, the Transaction does not suit your risk apatite level, and your investment objectives. Therefore, we conclude that, the Transaction is not suitable to you. If you have the desire to enter into the transaction, please accept the following:\n" +
                    "I, hereby, acknowledge that, I have reviewed my suitability report, as well as the transaction’s risks and details, and would like to execute the transaction.", TouchActions.SwipeMovement.VERTICAL);
            driver.touch().tap(termsCheckBox)
                    .tap(riskCheckBox)
                    .tap(summaryConfirmApplyBtn);
            Report.ReportManager.LogResult("micPass", "check all terms boxes and click on apply btn", "term boxes and apply btn are clicked Successfully");
            // Thread.sleep(20000);
            Actions actions = new Actions(driver.getDriver());
            actions.sendKeys(OtpReader.otpReader(driver, "NotUCM")).perform();
            //Thread.sleep(2000);
            utils.waitForElementToPresent(driver, trackMyApplications, 5);

            driver.verifyThat().element(trackYourApplicationBtn).exists().perform();
            driver.element().click(trackYourApplicationBtn);
            BaseTest.executionStatus = "Success";

        }
        return this;
    }


}

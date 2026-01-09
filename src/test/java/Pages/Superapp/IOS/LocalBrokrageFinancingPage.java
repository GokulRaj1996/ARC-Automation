package Pages.Superapp.IOS;

import Helper.OtpReader;
import Helper.utils;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.touch.offset.PointOption;
import io.qameta.allure.Step;
import org.apache.commons.lang3.StringUtils;
import org.junit.platform.commons.function.Try;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.mail.MessagingException;
import java.io.IOException;
import java.time.Duration;

import static Helper.OtpReader.otpReader;


public class LocalBrokrageFinancingPage {

    SHAFT.GUI.WebDriver driver;

    public LocalBrokrageFinancingPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    ////////// locators //////////

    private final By continueSplashBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/lms_intro_continue_button");
    private final By applyBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/lms_select_product_apply_button");
    private final By continueBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/lms_intro_continue_button");
    // private final By continueSuitabilityBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    private final By continueSuitabilityBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_row");
    private final By stocksCard = AppiumBy.accessibilityId("com.alrajhicapital:id/lms_collaterals_stocks_card_press");
    private final By firstStockRow = AppiumBy.accessibilityId("com.alrajhicapital:id/lms_collaterals_single_stock_row_container_0");
    private final By collateralsContinueBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/lms_collaterals_continue_button");
    private final By collateralsContinueBtnIOS = AppiumBy.accessibilityId("com.alrajhicapital:id/lms_collaterals_continue_button");
    private final By amountRequested = AppiumBy.accessibilityId("com.alrajhicapital:id/lms_amount_requested_amount_requested_input");
    private final By confirmAmountRequestedBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/lms_amount_requested_confirm_button");
    private final By createNewMurabahaPortfolioBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/create_murabaha_portfolio_button");
    private final By productsScrollView = AppiumBy.accessibilityId("com.alrajhicapital:id/lms_select_product_products_container");
    //    private final By overDraftProduct = AppiumBy.xpath("(//android.widget.TextView[@text=\"Murabaha Product Overdraft\"])[1]");
    private final By overDraftProduct = AppiumBy.accessibilityId("com.alrajhicapital:id/lms_murabaha_product_container_0");
    private final By summaryScrollView = AppiumBy.className("android.widget.ScrollView");
    private final By declarationCheckBox = AppiumBy.accessibilityId("com.alrajhicapital:id/lms_summary_declaration_check");
    private final By simahCheckBox = AppiumBy.accessibilityId("com.alrajhicapital:id/lms_summary_simah_check");
    private final By termsCheckBox = AppiumBy.accessibilityId("com.alrajhicapital:id/lms_summary_terms_check");
    private final By riskCheckBox = AppiumBy.accessibilityId("com.alrajhicapital:id/lms_summary_risks_check");
    private final By summaryConfirmApplyBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/lms_summary_confirm_apply_button");
    //    private final By test = AppiumBy.accessibilityId("com.alrajhicapital:id/lms_amount_requested_amount_requested_input com.alrajhicapital:id/text_press");
    private final By test = AppiumBy.accessibilityId("com.alrajhicapital:id/lms_amount_requested_amount_requested_input ﷼");
    private final By doneKeyBoardBtn = AppiumBy.accessibilityId("Done");
    private final By collateralCashCard = AppiumBy.accessibilityId("com.alrajhicapital:id/lms_collaterals_cash_card_press");
    private final By collateralCashInput = AppiumBy.accessibilityId("com.alrajhicapital:id/lms_collaterals_cash_input Amount");
    private final By trackYourApplicationBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_secondary_button_two");
    private final By goToHomeBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_secondary_button_one");
    private final By product_Apply_Btn = AppiumBy.accessibilityId("com.alrajhicapital:id/lms_select_product_apply_button");
    private final By colletral_Select_Portfolio = AppiumBy.accessibilityId("com.alrajhicapital:id/lms_collaterals_portfolio_select");
    private final By potrfolioFirstOption = By.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/-\"])[1]");

    private final By selectPortfollio = AppiumBy.accessibilityId("com.alrajhicapital:id/-");
    private final By clearBtn = AppiumBy.accessibilityId("com.alrajhicapital:id/lms_collaterals_cash_input_close");
    private final By MarginAs_DM = AppiumBy.accessibilityId("com.alrajhicapital:id/receive_margin_press");
    private final By Stocks_Option = AppiumBy.xpath("(//XCUIElementTypeOther[@name=\"com.alrajhicapital:id/stocks\"])[1]");
    private final By closeNumPad = AppiumBy.accessibilityId("com.alrajhicapital:id/lms_collaterals_investment_outside_arc_toggle ");
    private final By feedbackMsg = AppiumBy.accessibilityId("com.alrajhicapital:id/title_text");
    private final By summaryScrTitle_TXT = AppiumBy.accessibilityId("com.alrajhicapital:id/upm_header_title");
    private final By xMark_BTN  = AppiumBy.accessibilityId("com.alrajhicapital:id/kyc_lms_stepper_close_button");
    private final By continue_BTN  = AppiumBy.accessibilityId("com.alrajhicapital:id/feedback_sheet_first_button_column");
    private final By currentPortfolio  = AppiumBy.accessibilityId("com.alrajhicapital:id/lms_finance_allocation_current_portfolio_radio");
    private final By confirm_btn  = AppiumBy.accessibilityId("com.alrajhicapital:id/btn_confirm");
    private final By loader  = AppiumBy.accessibilityId("com.alrajhicapital:id/rajhi_loader_container");
    private final By cancelbtn  = AppiumBy.accessibilityId("com.alrajhicapital:id/pressable_item");
    


    Report.ReportManager ReportManager;

    /////// Actions ///////

    @Step("Select Overdraft product")
    public LocalBrokrageFinancingPage selectOverdraftProduct() throws InterruptedException, MessagingException, IOException {
        utils.waitForElementToDisappear(driver,loader,10);
        driver.element().click(continueSplashBtn);
        Report.ReportManager.LogResult("micPass", "Click on continueSplashBtn", "continue Splash Btn Clicked Successfully");
        utils.waitForElementToDisappear(driver,loader,10);
        driver.element().click(applyBtn);
        Report.ReportManager.LogResult("micPass", "Swipe on overDraftProduct", "overDraftProduct swiped Successfully");
        driver.touch().tap(continueSuitabilityBtn);
        Report.ReportManager.LogResult("micPass", "proceed suitability step", "suitability step proceeded Successfully");
        driver.touch().tap(collateralCashCard).tap(collateralCashInput).element().type(collateralCashInput, "5000").touch().hideNativeKeyboard();//nativeKeyboardKeyPress(TouchActions.KeyboardKeys.DONE);
        Report.ReportManager.LogResult("micPass", "enter collateral cash amount", "cash entered Successfully");
        driver.element().touch().tap(collateralsContinueBtn);
        Report.ReportManager.LogResult("micPass", "click on collateral continue btn", "continue btn clicked Successfully");
        driver.element().typeAppend(amountRequested, "1000").touch().hideNativeKeyboard().tap(confirmAmountRequestedBtn);
        Report.ReportManager.LogResult("micPass", "add amount request and click on confirm btn", "amount requested screen proceeded Successfully");
        utils.waitForElementToDisappear(driver,loader,10);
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
        utils.waitForElementToDisappear(driver,loader,20);
        String otp = otpReader(driver,"NotUCM");
        OtpReader.sendAction(driver, otp);
        utils.waitForElementToDisappear(driver,loader,20);
        Report.ReportManager.LogResult("micPass", "enter valid otp", "otp entered Successfully");
        driver.verifyThat().element(trackYourApplicationBtn).exists().perform();
        Report.ReportManager.LogResult("micPass", "validate that track your application exists", "track your application validated successfully");
        return this;
    }


    @Step("Select Overdraft product")
    public LocalBrokrageFinancingPage selectOverdraftProductIOS() throws InterruptedException, MessagingException, IOException {

        utils.waitForElementToDisappear(driver,loader,10);
        driver.element().click(continueSplashBtn);
        Report.ReportManager.LogResult("micPass", "Click on continueSplashBtn", "continue Splash Btn Clicked Successfully");
        utils.waitForElementToDisappear(driver,loader,10);
        driver.element().click(applyBtn);
        Report.ReportManager.LogResult("micPass", "Swipe on overDraftProduct", "overDraftProduct swiped Successfully");
        driver.touch().tap(continueSuitabilityBtn);
        Report.ReportManager.LogResult("micPass", "proceed suitability step", "suitability step proceeded Successfully");
        driver.element().verifyThat(collateralCashCard).exists().perform();
//        driver.touch().tap(collateralCashCard).element()
//                .click(collateralCashInput).click(clearBtn).typeAppend(collateralCashInput,"1000");
//        new TouchAction((PerformsTouchActions) driver.getDriver())
//                .tap(PointOption.point(125, 545))
//                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5))).perform();

//        driver.element().waitToBeReady(colletral_Select_Portfolio).click(colletral_Select_Portfolio);
//        driver.element().click(potrfolioFirstOption);
        Report.ReportManager.LogResult("micPass", "select portfolio", "portfolio selected Successfully");
        utils.waitForElementToDisappear(driver,loader,6);
        driver.element().touch().tap(collateralsContinueBtn);
        Report.ReportManager.LogResult("micPass", "click on collateral continue btn", "continue btn clicked Successfully");
        driver.element().click(test).typeAppend(test, "1000").touch().tap(doneKeyBoardBtn).tap(confirmAmountRequestedBtn);
        Report.ReportManager.LogResult("micPass", "add amount request and click on confirm btn", "amount requested screen proceeded Successfully");
        driver.element().touch().tap(createNewMurabahaPortfolioBtn);
        Report.ReportManager.LogResult("micPass", "Click on create new portfolio", "btn clicked Successfully");
        driver.touch()
                .tap(declarationCheckBox)
                .tap(simahCheckBox)
                .tap(termsCheckBox)
                .tap(riskCheckBox)
                .tap(summaryConfirmApplyBtn);
        Report.ReportManager.LogResult("micPass", "check all terms boxes and click on apply btn", "term boxes and apply btn are clicked Successfully");
//        Thread.sleep(20000);
        String otp = otpReader(driver,"NotUCM");
        OtpReader.sendAction(driver, otp);
        utils.waitForElementToDisappear(driver,loader,4);
        driver.verifyThat().element(trackYourApplicationBtn).exists().perform();
        return this;
    }


    @Step("Select Platinum product")
    public LocalBrokrageFinancingPage selectPlatinumProductIOS(int collateralCash, boolean stocksMargin) throws InterruptedException, MessagingException, IOException {
        utils.waitForElementToDisappear(driver,loader,20);
        Thread.sleep(Duration.ofSeconds(10));
        driver.element().click(continueSplashBtn);
        utils.tapOnElement(driver,continueSplashBtn,5);
//        Boolean status = null;
//        for (int i = 0; i < 2; i++) {
//            try {
//                status = driver.getDriver().findElement(continueSplashBtn).isDisplayed();
//            } catch (Exception e) {
//                status = false;
//            }
//            if (status) {
//                driver.element().click(continueSplashBtn);
//            }
//        }
        Report.ReportManager.LogResult("micPass", "Click on continueSplashBtn", "continue Splash Btn Clicked Successfully");
        utils.waitForElementToDisappear(driver,loader,10);
        utils.tapOnElement(driver,applyBtn,15);
//        driver.element().click(applyBtn);
        Report.ReportManager.LogResult("micPass", "Swipe on overDraftProduct", "overDraftProduct swiped Successfully");
        driver.touch().tap(continueSuitabilityBtn);
        Report.ReportManager.LogResult("micPass", "proceed suitability step", "suitability step proceeded Successfully");
//        driver.element().click(colletral_Select_Portfolio);
        utils.waitForElementToPresent(driver,collateralCashCard,10);
//        driver.touch().tap(collateralCashCard).element()
//                .click(collateralCashInput).click(clearBtn).click(collateralCashCard).typeAppend(collateralCashInput,String.valueOf(collateralCash))
//                .click(closeNumPad);
        driver.touch().tap(collateralCashCard);
        utils.tapOnElement(driver,cancelbtn,3);
        utils.tapOnElement(driver,collateralCashCard,3);
        driver.element().click(collateralCashInput);
       // driver.element().click(clearBtn);
        utils.waitForElementToDisappear(driver,loader,10);
        boolean eleStatus;
       try {
           eleStatus = driver.getDriver().findElement(collateralCashInput).isDisplayed();
       }
       catch (Exception e)
       {
           eleStatus = false
                   ;
       }
       if (!eleStatus)
       {
           driver.touch().tap(collateralCashCard);
       }
        //utils.waitForElementToDisappear(driver,collateralCashInput,10);
        driver.element().typeAppend(collateralCashInput, "600");
               // .click(closeNumPad);
        utils.tapByLocation(driver,202,590);
//        new TouchAction((PerformsTouchActions) driver.getDriver())
//                .tap(PointOption.point(125, 545))
//                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5))).perform();
//        driver.element().waitToBeReady(colletral_Select_Portfolio).click(colletral_Select_Portfolio);
//        driver.element().click(potrfolioFirstOption);
        Report.ReportManager.LogResult("micPass", "select portfolio", "portfolio selected Successfully");
        utils.waitForElementToPresent(driver,collateralsContinueBtn,10);
        driver.element().click(collateralsContinueBtn);
        Report.ReportManager.LogResult("micPass", "click on collateral continue btn", "continue btn clicked Successfully");
        if (stocksMargin) {
            driver.element().click(MarginAs_DM);
            Report.ReportManager.LogResult("micPass", "click on Margin As DM", "DM clicked Successfully");

            driver.element().click(Stocks_Option);
            Report.ReportManager.LogResult("micPass", "click on Stocks option", "Stocks clicked Successfully");
        }
        utils.waitForElementToPresent(driver,test,10);
        utils.tapByLocation(driver,test);
        //driver.element().clear(test)  ;
        driver.element().typeAppend(test,"600");
        driver.element().click(doneKeyBoardBtn);
        utils.tapOnElement(driver,confirmAmountRequestedBtn,5);
        Report.ReportManager.LogResult("micPass", "add amount request and click on confirm btn", "amount requested screen proceeded Successfully");
        utils.waitForElementToDisappear(driver,loader,10);
        utils.tapOnElement(driver,currentPortfolio,4);
        driver.element().verifyThat(confirm_btn).exists().perform();
        utils.tapOnElement(driver,confirm_btn,5);
        //driver.element().click(confirm_btn);
//        utils.waitForElementToPresent(driver,createNewMurabahaPortfolioBtn,10);
//        driver.element().verifyThat(createNewMurabahaPortfolioBtn).exists().perform();
//        driver.touch().tap(createNewMurabahaPortfolioBtn);
        Report.ReportManager.LogResult("micPass", "Click on create new portfolio", "btn clicked Successfully");
        utils.tapOnElement(driver,simahCheckBox,1);
        utils.tapOnElement(driver,riskCheckBox,1);
        utils.tapOnElement(driver,declarationCheckBox,1);
        utils.tapOnElement(driver,summaryConfirmApplyBtn,1);

        Report.ReportManager.LogResult("micPass", "check all terms boxes and click on apply btn", "term boxes and apply btn are clicked Successfully");
//        Thread.sleep(Duration.ofSeconds(20));
        String otp = otpReader(driver,"NotUCM");
        OtpReader.sendAction(driver, otp);

//        Actions actions = new Actions(driver.getDriver());
//        if (StringUtils.isNotEmpty(otp))
//        {
//            actions.sendKeys(otp).perform();
//        }

        utils.waitForElementToPresent(driver,feedbackMsg,10);
        driver.element().verifyThat(feedbackMsg).text().isEqualTo("Submitted successfully");
        driver.verifyThat().element(goToHomeBtn).exists().perform();
        driver.touch().tap(goToHomeBtn);
        return this;
    }

    @Step("Select OverDraft product")
    public LocalBrokrageFinancingPage selectOverDraftProd(String amount) throws InterruptedException, MessagingException, IOException {

        utils.waitForElementToDisappear(driver,loader,10);
        utils.tapOnElement(driver,continueSplashBtn,9);
//        Boolean status = null;
//        for (int i = 0; i < 2; i++) {
//            try {
//                status = driver.getDriver().findElement(continueSplashBtn).isDisplayed();
//            } catch (Exception e) {
//                status = false;
//            }
//            if (status) {
//                driver.element().click(continueSplashBtn);
//            }
//        }
        Report.ReportManager.LogResult("micPass", "Click on continueSplashBtn", "continue Splash Btn Clicked Successfully");
        Thread.sleep(5000);
        for (int i = 0; i < 5; i++) {
            System.out.println("Will try to Swipe");
            int startX1 = 378;
            int startY1 = 524;
            int endX1 = 53;
            int endY1 = 531;
            utils.MoveToByCoordinates(driver,startX1,startY1,endX1,endY1);
            System.out.println("Swipe Number:  " + i);
            Thread.sleep(5000);
        }
        driver.element().click(applyBtn);
        Report.ReportManager.LogResult("micPass", "Swipe on overDraftProduct", "overDraftProduct swiped Successfully");
        driver.touch().tap(continueSuitabilityBtn);
        Report.ReportManager.LogResult("micPass", "proceed suitability step", "suitability step proceeded Successfully");
        driver.element().verifyThat(collateralCashCard).exists().perform();
        driver.touch().tap(collateralCashCard);
        driver.element().click(clearBtn);
//        driver.touch().tap(collateralCashCard);
        Thread.sleep(3000);
        boolean eleStatus;
        try {
            eleStatus = driver.getDriver().findElement(collateralCashInput).isDisplayed();
        }
        catch (Exception e)
        {
            eleStatus = false;
        }
        if (!eleStatus)
        {
            driver.touch().tap(collateralCashCard);
        }
        driver.touch().tap(collateralCashInput).element().typeAppend(collateralCashInput, amount);
        Thread.sleep(2000);
        utils.tapByLocation(driver, 28, 421);
        Report.ReportManager.LogResult("micPass", "enter collateral cash amount", "cash entered Successfully");
        driver.element().touch().tap(collateralsContinueBtn);
        Report.ReportManager.LogResult("micPass", "click on collateral continue btn", "continue btn clicked Successfully");
        driver.element().click(test).typeAppend(test, amount).touch().tap(doneKeyBoardBtn).tap(confirmAmountRequestedBtn);
        Report.ReportManager.LogResult("micPass", "add amount request and click on confirm btn", "amount requested screen proceeded Successfully");
        driver.element().touch().tap(createNewMurabahaPortfolioBtn);
        Report.ReportManager.LogResult("micPass", "Click on create new portfolio", "btn clicked Successfully");
        driver.touch()
                .tap(declarationCheckBox)
                .tap(simahCheckBox)
                .tap(termsCheckBox)
                .tap(riskCheckBox)
                .tap(summaryConfirmApplyBtn);
        Report.ReportManager.LogResult("micPass", "check all terms boxes and click on apply btn", "term boxes and apply btn are clicked Successfully");
//        Thread.sleep(20000);
        String otp = otpReader(driver,"NotUCM");
        OtpReader.sendAction(driver, otp);
        Thread.sleep(10000);
        utils.tapByLocation(driver, 233, 800);
        return this;
    }


    @Step("Check If Create New Murabha Portfolio Clickable")
    public LocalBrokrageFinancingPage checkIfCreateNewMurabhaPortfolioClickable(int collateralCash, boolean stocksMargin) throws InterruptedException, MessagingException, IOException {

        utils.waitForElementToDisappear(driver,loader,10);
        driver.element().click(continueSplashBtn);
        Boolean status = null;
        for (int i = 0; i < 2; i++) {
            try {
                status = driver.getDriver().findElement(continueSplashBtn).isDisplayed();
            } catch (Exception e) {
                status = false;
            }
            if (status) {
                driver.element().click(continueSplashBtn);
            }
        }
        Report.ReportManager.LogResult("micPass", "Click on continueSplashBtn", "continue Splash Btn Clicked Successfully");
        utils.tapOnElement(driver,applyBtn,10);
        Report.ReportManager.LogResult("micPass", "Swipe on overDraftProduct", "overDraftProduct swiped Successfully");
        driver.touch().tap(continueSuitabilityBtn);
        Report.ReportManager.LogResult("micPass", "proceed suitability step", "suitability step proceeded Successfully");
        driver.element().verifyThat(collateralCashCard).exists().perform();
//        driver.touch().tap(collateralCashCard).element()
//                .click(collateralCashInput).click(clearBtn).click(collateralCashCard).typeAppend(collateralCashInput,String.valueOf(collateralCash))
//                .click(closeNumPad);
        driver.touch().tap(collateralCashCard).element()
                .click(collateralCashInput).click(clearBtn);
        utils.waitForElementToDisappear(driver,loader,4);
        boolean eleStatus;
        try {
            eleStatus = driver.getDriver().findElement(collateralCashInput).isDisplayed();
        }
        catch (Exception e)
        {
            eleStatus = false;
        }
        if (!eleStatus)
        {
            driver.touch().tap(collateralCashCard);
        }
        driver.element().typeAppend(collateralCashInput, String.valueOf(collateralCash))
                .click(closeNumPad);
//        new TouchAction((PerformsTouchActions) driver.getDriver())
//                .tap(PointOption.point(125, 545))
//                .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(5))).perform();
//        driver.element().waitToBeReady(colletral_Select_Portfolio).click(colletral_Select_Portfolio);
//        driver.element().click(potrfolioFirstOption);
        Report.ReportManager.LogResult("micPass", "select portfolio", "portfolio selected Successfully");
        utils.waitForElementToPresent(driver,collateralsContinueBtn,10);
        driver.element().click(collateralsContinueBtn);
        Report.ReportManager.LogResult("micPass", "click on collateral continue btn", "continue btn clicked Successfully");
        if (stocksMargin) {
            driver.element().click(MarginAs_DM);
            Report.ReportManager.LogResult("micPass", "click on Margin As DM", "DM clicked Successfully");

            driver.element().click(Stocks_Option);
            Report.ReportManager.LogResult("micPass", "click on Stocks option", "Stocks clicked Successfully");
        }
        driver.element().click(test)
                .typeAppend(test, String.valueOf(collateralCash))
                .touch().tap(doneKeyBoardBtn)
                .tap(confirmAmountRequestedBtn);
        Report.ReportManager.LogResult("micPass", "add amount request and click on confirm btn", "amount requested screen proceeded Successfully");
        utils.waitForElementToPresent(driver,createNewMurabahaPortfolioBtn,10);
        driver.touch().tap(createNewMurabahaPortfolioBtn);
        driver.element().verifyThat(summaryScrTitle_TXT).exists();
        Report.ReportManager.LogResult("micPass", "Click on create new portfolio", "btn clicked Successfully");
        return this;
    }


    @Step("Close Local Brokerage Application")
    public LocalBrokrageFinancingPage closeLBApplication()  {
        new TopBar(driver).clickOnBackBtn();
        driver.element().verifyThat(xMark_BTN).exists().perform();
        driver.element().click(xMark_BTN);
        driver.element().verifyThat(continue_BTN).exists().perform();
        driver.element().click(continue_BTN);
        Report.ReportManager.LogResult("micPass", "Close Local Brokerage Application", "Closed successfully");
        return this;
    }

    @Step("Close Local Brokerage Application")
    public LocalBrokrageFinancingPage cancelbtn()  {
        driver.element().verifyThat(cancelbtn).exists().perform();
        driver.element().click(cancelbtn);
        Report.ReportManager.LogResult("micPass", "click cancelbtn on amount tab", "Clicked successfully");
        return this;
    }





}

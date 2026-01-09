package Pages.Superapp.Android;

import Helper.utils;
import Pages.Superapp.SanityPages.ASA_16402_Save_Prefered_Portfolio;
import Report.ReportManager;
import Tests.BaseTest;
import com.shaft.driver.SHAFT;
import com.shaft.gui.element.TouchActions;
import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;

public class InvestmentFundsDetailsPage {
    private SHAFT.GUI.WebDriver driver;
    Report.ReportManager ReportManager;

    public InvestmentFundsDetailsPage(SHAFT.GUI.WebDriver driver) {
        this.driver = driver;
    }

    /////////// Locators ///////////
    private final By fundDetailsCard = By.id("com.alrajhicapital:id/if_fund_detail_product_fund");
    private final By investBtn = By.id("com.alrajhicapital:id/invest_button");


    private final By editbtn = By.id("com.alrajhicapital:id/if_suitability_edit_save_button");
    private final By quest1 = By.id("com.alrajhicapital:id/if_suitability_step_question_0_dropdown");
    private final By quest2 = By.id("com.alrajhicapital:id/if_suitability_step_question_1_dropdown");
    private final By quest3 = By.id("com.alrajhicapital:id/if_suitability_step_question_2_dropdown");
    private final By quest4 = By.id("com.alrajhicapital:id/if_suitability_step_question_3_dropdown");
    private final By quest5 = By.id("com.alrajhicapital:id/if_suitability_step_question_4_dropdown");
    private final By quest6 = By.id("com.alrajhicapital:id/if_suitability_step_question_5_dropdown");
    private final By feedback = By.id("com.alrajhicapital:id/feedback_sheet_title");
    public final By compare = By.xpath("//android.widget.TextView[@text='Compare']");
    public final By iF_Order_Amount = By.id("com.alrajhicapital:id/order_details_order_amount");
    public final By iF_Order_Quantity = By.id("com.alrajhicapital:id/order_details_order_number_of_units");
    public final By iF_Order_UnitPrice = By.id("com.alrajhicapital:id/order_details_order_unit_price");
    public final By iF_Order_PortfolioName = By.id("com.alrajhicapital:id/order_details_order_portfolio_name");
    public final By iF_OrderDetails_CreateDate = By.id("com.alrajhicapital:id/order_details_date_0");
    public final By iF_OrderDetails_EvaluationDate = By.id("com.alrajhicapital:id/order_details_date_1");
    public final By iF_OrderDetails_ExecutionDate = By.id("com.alrajhicapital:id/order_details_date_2");
    public final By view_more = By.id("com.alrajhicapital:id/if_funds_product_fund_0view_more_less_button_text");
    public final By view_less = By.id("com.alrajhicapital:id/if_funds_product_fund_0view_more_less_button_text");
    public final By subscriptionFee = By.xpath("//android.widget.TextView[@text='Subscription Fee']");
    public final By firstInvest = By.id("com.alrajhicapital:id/if_funds_product_fund_0");
    public final By scroll = By.xpath("//android.widget.ScrollView");
    public final By verifyInvest = By.id("com.alrajhicapital:id/invest_button");
    private By questionaries(int index) {
        return By.id("com.alrajhicapital:id/if_suitability_step_question_" + String.valueOf(index) + "_dropdown");
    }

    private By answerSheetRadioButton(int index) {
        return By.id("com.alrajhicapital:id/radio_button_sheet_container_" + String.valueOf(index));
    }


    /// Actions ///

    @Step("Verify on Funds details card")
    public InvestmentFundsDetailsPage verifyOnFundDetailsCard() {
        ReportManager = new ReportManager(driver);
        driver.verifyThat().element(fundDetailsCard).exists().perform();
        ReportManager.LogResult("micPass", "verify On Fund Details Card", "verify On Fund Details Card verified Sucessfully");
        return this;
    }

    @Step("Click on invest button")
    public InvestmentFundsDetailsPage clickOnInvestBtn() {
        ReportManager = new ReportManager(driver);
        driver.touch().tap(investBtn);
        ReportManager.LogResult("micPass", "click On invest btn", "btn clicked Sucessfully");
        return this;
    }

    public InvestmentFundsDetailsPage clickEdit_SaveBtn() {
        ReportManager = new ReportManager(driver);
        driver.touch().tap(editbtn);
        ReportManager.LogResult("micPass", "click On invest btn", "btn clicked Sucessfully");
        return this;
    }

    public InvestmentFundsDetailsPage answerForTheQuestionaries(int Answ1, int Answ2, int Answ3, int Answ4, int Answ5, int Answ6) throws InterruptedException {
        //utils.tapByLocation(driver, tradingSessionDropDown);
        for (int i = 0; i <= 5; i++) {
            driver.element().verifyThat(questionaries(i)).exists().perform();
            driver.touch().tap(questionaries(i));
            if (i == 0)
                driver.element().click(answerSheetRadioButton(Answ1));
            if (i == 1)
                driver.element().click(answerSheetRadioButton(Answ2));
            if (i == 2)
                driver.element().click(answerSheetRadioButton(Answ3));
            if (i == 3)
                driver.element().click(answerSheetRadioButton(Answ4));
            if (i == 4)
                driver.element().click(answerSheetRadioButton(Answ5));
            if (i == 5)
                driver.element().click(answerSheetRadioButton(Answ6));
        }

        ReportManager.LogResult("micPass", "trading session are available", "Sessions validated successfully");
        BaseTest.executionStatus = "Success";
        return this;
    }

    public InvestmentFundsDetailsPage validateFeedBackMessage(String ExpectedMessage) {
        try {
            ReportManager = new ReportManager(driver);
            String actualMessage = null;

            actualMessage = driver.getDriver().findElement(feedback).getText();
            Assert.assertEquals(actualMessage, ExpectedMessage);
            BaseTest.executionStatus = "Success";

        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    @Step("verify Compare Displayed")
    public InvestmentFundsDetailsPage verify_Display_CompareBtnAndClick() {
        driver.element().isElementDisplayed(compare);
        ReportManager.LogResult("micPass", "Verify Display The Compare Button", "Displayed the Compare Button Successfully");
        driver.element().click(compare);
        ReportManager.LogResult("micPass", "Click on Compare Button", "Clicked on Compare button");
        BaseTest.executionStatus = "Success";
        return this;
    }

    @Step("Verify Investment Order Tracker Details")
    public InvestmentFundsDetailsPage verify_InProgress_BuyOrder_OrderTrackerDetails() {
        driver.element().verifyThat(iF_Order_Amount).exists();
        Report.ReportManager.LogResult("micPass", "Verify Display the Order Amount", "Displayed Order Amount Successful");
        driver.element().verifyThat(iF_Order_Quantity).exists();
        Report.ReportManager.LogResult("micPass", "Verify Display the Order Quantity", "Displayed Order Quantity Successful");
        driver.element().verifyThat(iF_Order_UnitPrice).exists();
        Report.ReportManager.LogResult("micPass", "Verify Display the Order UnitPrice", "Displayed Order UnitPrice Successful");
        driver.element().verifyThat(iF_Order_PortfolioName).exists();
        Report.ReportManager.LogResult("micPass", "Verify Display the Order PortfolioName", "Displayed Order PortfolioName Successful");
        driver.element().verifyThat(iF_OrderDetails_CreateDate).exists();
        Report.ReportManager.LogResult("micPass", "Verify Display the Order CreateDate", "Displayed Order CreateDate Successful");
        driver.element().verifyThat(iF_OrderDetails_EvaluationDate).exists();
        Report.ReportManager.LogResult("micPass", "Verify Display the Order EvaluationDate", "Displayed Order EvaluationDate Successful");
        driver.element().verifyThat(iF_OrderDetails_ExecutionDate).exists();
        Report.ReportManager.LogResult("micPass", "Verify Display the Order ExecutionDate", "Displayed Order ExecutionDate Successful");
        return this;
    }
    @Step("Verify Investment Order Tracker Details")
    public InvestmentFundsDetailsPage click_view_more() {
        driver.element().verifyThat(view_more).exists();
        driver.element().click(view_more);
        driver.element().verifyThat(subscriptionFee).exists();
        //driver.element().click(subscriptionFee);
        driver.touch().swipeElementIntoView(scroll,view_less, TouchActions.SwipeDirection.DOWN);
        driver.element().click(view_less);
        driver.element().click(firstInvest);
        driver.element().verifyThat(verifyInvest).exists();
        return this;
    }
}

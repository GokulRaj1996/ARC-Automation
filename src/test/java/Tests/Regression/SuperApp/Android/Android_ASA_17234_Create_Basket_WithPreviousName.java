package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.SaudiMarketOrders;
import Pages.Superapp.Android.SuperAppLogin;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class Android_ASA_17234_Create_Basket_WithPreviousName extends BaseTest {

    SuperAppLogin superapplogin;
    SaudiMarketOrders saudiMarketOrders;
    ReportManager ReportManager;
    Footer footer;

    @Test()
    public void VerifyCreateBasketWithPreviousName() {
        superapplogin = new SuperAppLogin(driver);
        saudiMarketOrders = new SaudiMarketOrders(driver);
        ReportManager = new ReportManager(driver);
        footer = new Footer(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Regression_ASA_17234_CreateBasketWithPreviousName", scriptname);

            footer.clickOnOrders();
            saudiMarketOrders.clickCreateNewBasket()
                    .enterNewBasketName()
                    .clickConditionCheckBox()
                    .selectType()
                    .selectOperand()
                    .selctCriteria()
                    .valueInput()
                    .selectDate()
                    .clickConfirmBtnAndVerifySuccessMessage()
                    .createBasketWithSameName()
                    .verifyDelete_ExecutedBasket();
                   // .clickDeleteBasket();
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Create_BasketWithPreviousName",
                    "Error on Verify_Create_BasketWithPreviousName: /n" + e.getMessage());
            e.printStackTrace();

        }
    }

}
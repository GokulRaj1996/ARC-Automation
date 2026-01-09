package Tests.Regression.SuperApp.Android;


import Pages.Superapp.Android.Footer;
import Pages.Superapp.Android.SaudiMarketOrders;
import Pages.Superapp.Android.SuperAppLogin;
import Pages.Superapp.Android.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import static Pages.UCM.IOS.UCM_Transaction_MasterPage.driver;

public class Android_ASA_17217_Check_Delete_Basket_Positive_Negative_E2E extends BaseTest{

    Pages.Superapp.Android.SuperAppLogin superapplogin;
    SaudiMarketOrders saudiMarketOrders;
    ReportManager ReportManager;
    String scriptname = this.getClass().getSimpleName();

    @Test(priority = 1)
    public void VerifyCreateBasketWithPreviousName() {
        try {
            superapplogin = new SuperAppLogin(driver);
            saudiMarketOrders = new SaudiMarketOrders(driver);
            ReportManager = new ReportManager(driver);
            ReportManager.CreateResultFile("Regression_ASA_17217_DeleteBasketPositiveNegativeE2E", scriptname);
            new TopBar(driver).checkAndDisableLiteMode();
            new Footer(driver).clickOnOrders();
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
                    .clickDeleteBasket();
            BaseTest.executionStatus="Success";
            //  ReportManager.navigatetoHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Create_BasketWithPreviousName",
                    "Error on Verify_Create_BasketWithPreviousName: /n" + e.getMessage());
            e.printStackTrace();

        }
    }


}

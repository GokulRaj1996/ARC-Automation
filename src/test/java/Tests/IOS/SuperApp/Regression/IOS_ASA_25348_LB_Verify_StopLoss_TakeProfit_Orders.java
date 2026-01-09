package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25348_LB_Verify_StopLoss_TakeProfit_Orders extends BaseTest {
    @Test(priority = 1)
    public void LB_Verify_StopLoss_TakeProfit_Orders() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("LB_Verify_StopLoss_TakeProfit_Orders", scriptName);
            new TopBar(driver).checkAndDisableLiteMode();
            new TopBar(driver).selectProductOption("saudi market");
            new Footer(driver).clickOnOrders();
            new OrdersPage(driver)
                    .clickOnCancelledTab()
                    .clickOnDeferredTab()
                    .clickOnConditionalTab()
                    .clickOnStopLossTab()
                    .validateOrdersExistInTab()
                    .validateStopLossDetails()
                    .clickOnEditBtn();
            new TradePadSaudiPage(driver)
                    .clickOnPlusBtnEditPage()
                    .clickOnEditOrderBtn()
                    .clickOnConfirmEditOrderBtn()
                    .clickOnViewActiveOrderBtn();
            new OrdersPage(driver)
                    .clickOnStopLossTab()
                    .validateOrdersExistInTab()
                    .clickOnAlertBtn();
            new AlertPage(driver)
                    .editAlertChannels()
                    .selectAlertType()
                    .enterAlertValue()
                    .selectAlertOperator()
                    .selectAlertExpDate()
                    .clickOnAlertSaveBtn()
                    .clickOnDoneBtn();
            new TopBar(driver).clickOnBackTradeBtn();
            new OrdersPage(driver)
                    .clickOnStopLossTab()
                    .validateOrdersExistInTab()
                    .clickOnCancelBtn()
                    .validateOnSuccessTxt("CancelOrder");
            new HomePage(driver).validateOnHomeScrExist();
            BaseTest.executionStatus = "Success";
            //BackToHome
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "LB_Verify_StopLoss_TakeProfit_Orders", "Error on LB_Verify_StopLoss_TakeProfit_Orders: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}

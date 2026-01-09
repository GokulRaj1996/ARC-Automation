package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.*;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_25352_LB_Verify_StopLoss_TakeProfit_EditAlertDelete_Orders extends BaseTest {

    @Test(priority = 1)
    public void LB_Verify_StopLoss_TakeProfit_EditAlertDelete_Orders() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_ASA_25352_LB_Verify_StopLoss_TakeProfit_EditAlertDelete_Orders", scriptName);
            Thread.sleep(5000);
            new Footer(driver).clickOnOrders();
            new TopBar(driver).selectProductOption("all products");
            new OrdersPage(driver)
                    .clickOnSaudiMarketTab()
                    .clickOnCancelledTab()
                    .clickOnDeferredTab()
                    .clickOnConditionalTab()
                    .clickOnStopLossTab()
                    .validateOrdersExistInTab().clickOnEditBtn();
            new TradePadSaudiPage(driver).clickOnPlusBtnEditPage().clickOnEditOrderBtn()
                    .clickOnConfirmEditOrderBtn().clickOnViewActiveOrderBtn();
            new OrdersPage(driver).clickOnStopLossTab().validateOrdersExistInTab().clickOnAlertBtn();
            new AlertPage(driver).editAlertChannels().selectAlertType().enterAlertValue().selectAlertOperator()
                    .selectAlertExpDate().clickOnAlertSaveBtn().clickOnDoneBtn();
            new TopBar(driver).clickOnBackTradeBtn();
            new OrdersPage(driver).clickOnStopLossTab().validateOrdersExistInTab().clickOnCancelBtn();
//            new OrdersPage(driver).clickOnTakeProfitTab().validateOrdersExistInTab().clickOnEditBtn();
            new HomePage(driver).validateOnHomeScrExist();

            BaseTest.executionStatus = "Success";

            //BackToHome
            new Footer(driver).clickOnHome();

            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "LB_Verify_StopLoss_TakeProfit_EditAlertDelete_Orders", "Error on LB_Verify_StopLoss_TakeProfit_EditAlertDelete_Orders: /n" + e.getMessage());
            e.printStackTrace();

        }

    }

}

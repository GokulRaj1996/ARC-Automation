package Tests.IOS.SuperApp.Regression;

import Helper.utils;
import Pages.Superapp.IOS.BasketPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.OrdersPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_28946_Verify_FunctionalityOf_EditBasketOrder extends BaseTest {

    @Test(description = "Verify_FunctionalityOf_EditBasketOrder")
    public void Verify_FunctionalityOf_EditBasketOrder() throws Exception {
        try {
            ReportManager.CreateResultFile("IOS_ASA_28946_Verify_FunctionalityOf_EditBasketOrder", this.getClass().getSimpleName());
            new TopBar(driver).selectProductOption("saudi market");
            new Footer(driver).clickOnOrders();
            new OrdersPage(driver)
                    .clickOnBasketTab()
                    .clickOnCreateBasketBtn()
                    .enterBasketName("   ")
                    .verifyConfirmBasketBtn("disabled")
                    .enterBasketName(utils.generatingRandomStringBounded(4))
                    .clickOnBasketCondition()
                    .selectBasketType(0)
                    .selectBasketOperand(0)
                    .selectBasketCriteria(0)
                    .enterBasketValue(1)
                    .selectBasketDate()
                    .clickOnBasketConfirm()
                    .validateOnSuccessTxt("successfully")
                    .clickOnEditBasketBtn(0);
            new BasketPage(driver)
                    .selectBasketDate()
                    .selectTodayDate()
                    .clickOnEditBasket()
                    .validateSuccessEditMssg()
                    .clickOk();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "IOS_ASA_28946_Verify_FunctionalityOf_EditBasketOrder"
                    , "Error : IOS_ASA_28946_Verify_FunctionalityOf_EditBasketOrder: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
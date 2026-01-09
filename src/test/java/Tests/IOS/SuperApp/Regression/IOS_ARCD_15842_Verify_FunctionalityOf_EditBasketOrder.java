package Tests.IOS.SuperApp.Regression;

import Pages.Superapp.IOS.BasketPage;
import Pages.Superapp.IOS.Footer;
import Pages.Superapp.IOS.OrdersPage;
import Pages.Superapp.IOS.TopBar;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ARCD_15842_Verify_FunctionalityOf_EditBasketOrder extends BaseTest {

    @Test(description = "Verify_FunctionalityOf_EditBasketOrder")
    public void Verify_FunctionalityOf_EditBasketOrder() throws Exception {
        try {
            ReportManager.CreateResultFile("Verify_FunctionalityOf_EditBasketOrder", this.getClass().getSimpleName());
            new Footer(driver).clickOnOrders();
            new TopBar(driver).checkAndSelectProduct("all products");
            new OrdersPage(driver)
                    .clickOnBasketTab()
                    .clickOnEditBasketBtn(0);
             new BasketPage(driver).selectBasketDate()
                    .selectTodayDate()
                     .clickOnEditBasket()
                     .validateSuccessEditMssg()
                     .clickOk();
            BaseTest.executionStatus = "Success";
            new Footer(driver).clickOnHome();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_FunctionalityOf_EditBasketOrder"
                    , "Error : Verify_FunctionalityOf_EditBasketOrder: /n" + e.getMessage());
            e.printStackTrace();
        }
    }
}
package Tests.Regression.SuperApp.Android;

import Helper.OtpReader;
import Pages.Superapp.Android.*;
import Pages.Web.LoginPage;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

import javax.mail.MessagingException;

public class Android_ASA_17679_Cash_transfer_From_Discoverpage extends BaseTest {
    Report.ReportManager ReportManager;
    Footer footer;
    DiscoverPage discover;
    HomePage homepage;
    CashTransfersPage cashTransfer;
    String scriptname = this.getClass().getSimpleName();

    @Test(description = "LB || Cash Transfer || To Verify user is able to navigate cash transfer from Discover page || Android")
    public void addCashToSaudiMarket() throws MessagingException, InterruptedException {
        ReportManager = new ReportManager(driver);
        footer = new Footer(driver);
        homepage = new HomePage(driver);
        discover = new DiscoverPage(driver);
        cashTransfer = new CashTransfersPage(driver);
        try {
            ReportManager.CreateResultFile("Regression_ASA_17679_Cash Transfer_Verify_user_able_navigate_cash_transfer_from_Discover", scriptname);

            footer.clickOnDiscover();
            discover.click_SM_Portfolio();
            new SaudiPortfolioPage(driver).SM_selectPortfolio();
            new HomePage(driver).clickOnAddCashBtn()
                    .clickOnArbAccountsBtn();
            cashTransfer
                    .clickselectARB()
                    .enterCashAmount("1")
                    .clickOnArbTransferBtn()
                    .clickOnConfirmBtn();
          new CashTransfersPage(driver).enterOtp();
                   // .enterOtp()
                    // .validateOnSuccessTxt()
                 cashTransfer   .clickOnDoneBtn();
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify user is able to navigate cash transfer from Discover page",
                    "Error on  Verify user is able to navigate cash transfer from Discover page: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

}

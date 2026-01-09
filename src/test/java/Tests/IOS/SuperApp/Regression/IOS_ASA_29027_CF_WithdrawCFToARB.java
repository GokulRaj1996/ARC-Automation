    package Tests.IOS.SuperApp.Regression;

    import Pages.Superapp.IOS.*;
    import Report.ReportManager;
    import Tests.BaseTest;
    import org.testng.annotations.Test;

    public class IOS_ASA_29027_CF_WithdrawCFToARB extends BaseTest {
        ReportManager reportManager;

        @Test(description = "IOS_ASA_29027_CF_WithdrawCFToARB",groups = {"regression"})
        public void CF_WithdrawCFToARB() {
            reportManager = new ReportManager(driver);
            try {
                ReportManager.CreateResultFile("IOS_ASA_29027_CF_WithdrawCFToARB", this.getClass().getSimpleName());
                new TopBar(driver).selectProductOption("crowd fund");
                new PortfoliosPage(driver)
                        .clickOnCFPortfolio();
                new CashTransfersPage(driver)
                        .clickonTransfer()
                        .clickOnDestinationBtn()
                        .selectArbBank()
                        .enterCashAmount("5")
                        .clickOnTransferCash()
                        .clickOnConfirm()
                        .enterOtp()
                        .validateOnSuccessTxt("successfully");
                BaseTest.executionStatus = "Success";
                ReportManager.closeSurvey();
                new TopBar(driver).clickOnBackBtn();
                new TopBar(driver).clickOnBackBtn();
                ReportManager.TestCaseExecutiveSummary();
            } catch (Exception e) {
                ReportManager.LogResult("micFail", "IOS_ASA_29027_CF_WithdrawCFToARB",
                        "Error on IOS_ASA_29027_CF_WithdrawCFToARB: /n" + e.getMessage());
                e.printStackTrace();
            }

        }
    }

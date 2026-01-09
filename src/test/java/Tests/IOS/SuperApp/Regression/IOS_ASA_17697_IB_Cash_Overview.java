    package Tests.IOS.SuperApp.Regression;

    import Pages.Superapp.IOS.*;
    import Report.ReportManager;
    import Tests.BaseTest;
    import org.testng.annotations.Test;

    public class IOS_ASA_17697_IB_Cash_Overview extends BaseTest {

        @Test(description = "IOS_ASA_17697_IB_Cash_Overview",groups = {"regression"})
        public void cashOverview() {
            String scriptName = this.getClass().getSimpleName();
            try {
                ReportManager.CreateResultFile("IOS_ASA_17697_IB_Cash_Overview", scriptName);
               new HomePage(driver).clickOnTotalCash();
               new CashOverviewPage(driver).verifyTotalBalance();
                BaseTest.executionStatus = "Success";
                ReportManager.TestCaseExecutiveSummary();
            } catch (Exception e) {
                ReportManager.LogResult("micFail", "IOS_ASA_17697_IB_Cash_Overview",
                        "Error on IOS_ASA_17697_IB_Cash_Overview: /n" + e.getMessage());
                e.printStackTrace();
            }

        }
    }

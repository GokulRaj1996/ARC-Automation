package Tests.IOS.SuperApp.Regression;


import Pages.Superapp.IOS.DiscoverPage;
import Pages.Superapp.IOS.Footer;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_UCM_11843_Subscribe_IPO_Request extends BaseTest {

    @Test(description = "Check customer can select source of cash from AM Portfolio || IOS")

    public void Subscribe_IPO_Request() {
        String scriptName = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("IOS_UCM_11843_Subscribe_IPO_Request", scriptName);
            new Footer(driver).clickOnDiscover();
            new DiscoverPage(driver).clickOnIpoServicesBtn()
                    .clickOnIpocompany()
                    .shareNumber("100");
            BaseTest.executionStatus = "Success";
            ReportManager.TestCaseExecutiveSummary();

        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Enable_Unlimited_Investment_Amount","Enable_Unlimited_Investment_Amount"+ e.getMessage());


            e.printStackTrace();
        }
    }
}

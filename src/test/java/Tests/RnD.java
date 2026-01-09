package Tests;


import Pages.UPM.IOS.*;
import Report.ReportManager;
import org.testng.annotations.Test;

public class RnD extends BaseTest {


    @Test(description = "UPM_6576_ARBSaudi_Subscribe_in_International_Brokerage")
    public void UPM_6576_ARBSaudi_Subscribe_in_International_Brokerage() {
        String scriptname = "UPM_6576_ARBSaudi_Subscribe_in_International_Brokerage";
        reportManager = new ReportManager(driver);
        upmProduct_flag = true;
        try {
            ReportManager.clickSkip();
            ReportManager.CreateResultFile("UPM_6576_ARBSaudi_Subscribe_in_International_Brokerage", scriptname);
            new InternationalBrokeragePage(driver).SubscribeInInternationalBrokerage();
            BaseTest.executionStatus = "Success";
//            new HomePage(driver).Logout();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "UPM_6576_ARBSaudi_Subscribe_in_International_Brokerage",
                    "Error on UPM_6576_ARBSaudi_Subscribe_in_International_Brokerage: /n" + e.getMessage());
            e.printStackTrace();
        }
    }

}

package Tests.IOS.ROBO.Sanity;

import Pages.ROBO.SanityPages.Robo_ASA_16932_AddCash_Confirmation_IOS;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_Robo_ASA_16932_AddCash_Confirmation extends BaseTest {
    @Test(description = "ASA-16921||Robo|| Add Cash to Robo || Check the Confirmation screen (Source SAR & USD)- IOS")
    public void verify_AddCash_Robo_Confirmation()
    {
        String scriptname=this.getClass().getSimpleName();
        try{
            ReportManager.CreateResultFile("Add Cash to Robo Portfoilo",scriptname);
        new Robo_ASA_16932_AddCash_Confirmation_IOS(driver)
                .verifyAddCash_Robo_IOS();
        ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail","Verify the Add the Cash to the Robo Portfolio",e.getMessage());
            e.printStackTrace();
        }
    }
}

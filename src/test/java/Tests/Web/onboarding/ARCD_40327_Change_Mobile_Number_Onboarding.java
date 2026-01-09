package Tests.Web.onboarding;
import Report.ReportManager;
import Tests.BaseTest;
import Tests.BaseTestWeb;
import org.testng.annotations.Test;
public class ARCD_40327_Change_Mobile_Number_Onboarding extends BaseTestWeb{

    ReportManager reportManager;
    @Test(priority = 1)
    public void ARCD_40327_Change_Mobile_Number_Onboarding() throws InterruptedException {
        reportManager = new ReportManager(driver);
        String scriptname = "ARCD_40327_Change_Mobile_Number_Onboarding";
        try {
            ReportManager.CreateResultFile("ARCD_40327_Change_Mobile_Number_Onboarding",scriptname);
            loginPage.checkOpenInvestmentAcButton();
            openAccountPage.validateOpenAccountPage().setClickLetsStartButton().enterNationalIdAndMobileNo("2912712730","549283685");
            BaseTest.executionStatus="Success";
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "ARCD_40327_Change_Mobile_Number_Onboarding",
                    "Error on ARCD_40327_Change_Mobile_Number_Onboarding    : /n" + e.getMessage());
            e.printStackTrace();
        }
    }




}

package Tests.IOS.SuperApp.SuperAppOutDatedTCs;
import Pages.Superapp.SanityPages.ASA_17144_ExploreSector_Functionality;
import Pages.Superapp.IOS.SuperAppLogin;
import Report.ReportManager;
import Tests.BaseTest;
import org.testng.annotations.Test;

public class IOS_ASA_17144_ExploreSector_Functionality extends BaseTest{

    SuperAppLogin superapplogin;
    Report.ReportManager ReportManager;

    ASA_17144_ExploreSector_Functionality verifyExploreSectorFunctionality;

    @Test(priority = 1)
    public void verifyExploreSectorFunctionality() {
        superapplogin = new SuperAppLogin(driver);
        ReportManager = new ReportManager(driver);
        verifyExploreSectorFunctionality = new ASA_17144_ExploreSector_Functionality(driver);
        String scriptname = this.getClass().getSimpleName();
        try {
            ReportManager.CreateResultFile("Verify_Explore_Sector_Functionality",scriptname);
            verifyExploreSectorFunctionality.verifyExploreSectorFunctionality();
            ReportManager.TestCaseExecutiveSummary();
        } catch (Exception e) {
            ReportManager.LogResult("micFail", "Verify_Explore_Sector_Functionality",
                    "Error on Verify_Explore_Sector_Functionality: /n" + e.getMessage());
            e.printStackTrace();

        }
    }



}
